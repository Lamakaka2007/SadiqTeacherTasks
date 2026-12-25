package az.khazar.library;

import az.khazar.library.repository.BookRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.ResultActions;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

// Tasks 1-3: the REST API
@SpringBootTest
@AutoConfigureMockMvc
class BookRestApiTest {

    private static final String GOOD_BOOK = """
            {"title":"1984","author":"George Orwell","isbn":"9780451524935","pages":328}
            """;

    @Autowired
    private MockMvc mvc;

    @Autowired
    private BookRepository repository;

    @BeforeEach
    void clearDatabase() {
        repository.deleteAll();
    }

    private ResultActions send(String json) throws Exception {
        return mvc.perform(post("/api/books").contentType(MediaType.APPLICATION_JSON).content(json));
    }

    @Test
    void goodBookIsSavedAndListed() throws Exception {
        send(GOOD_BOOK)
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").isNumber())
                .andExpect(jsonPath("$.available").value(true))
                .andExpect(jsonPath("$.isbn").doesNotExist());

        mvc.perform(get("/api/books"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(1))
                .andExpect(jsonPath("$[0].title").value("1984"));
    }

    @Test
    void badBookReturns400WithAllFieldErrors() throws Exception {
        send("""
                {"title":"","author":"","isbn":"123","pages":0}
                """)
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.status").value(400))
                .andExpect(jsonPath("$.message").value("Check your data"))
                .andExpect(jsonPath("$.fieldErrors.title").value("Title is required"))
                .andExpect(jsonPath("$.fieldErrors.author").value("Author is required"))
                .andExpect(jsonPath("$.fieldErrors.isbn").value("ISBN must have 13 digits"))
                .andExpect(jsonPath("$.fieldErrors.pages").value("A book must have at least 1 page"));
        assertEquals(0, repository.count());
    }

    @Test
    void emptyJsonReturns400() throws Exception {
        send("{}")
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.fieldErrors.length()").value(4));
    }

    @Test
    void titleLongerThan200Returns400() throws Exception {
        send(GOOD_BOOK.replace("1984", "a".repeat(201)))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.fieldErrors.title").value("Title is too long"));
    }

    @Test
    void missingBookReturns404() throws Exception {
        mvc.perform(get("/api/books/999"))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.message").value("Book not found: 999"));
    }

    @Test
    void sameIsbnTwiceReturns409() throws Exception {
        send(GOOD_BOOK).andExpect(status().isOk());
        send(GOOD_BOOK)
                .andExpect(status().isConflict())
                .andExpect(jsonPath("$.message").value("A book with ISBN 9780451524935 already exists"));
        assertEquals(1, repository.count());
    }
}
