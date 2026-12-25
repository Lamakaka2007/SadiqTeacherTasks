package az.khazar.library;

import az.khazar.library.entity.Book;
import az.khazar.library.repository.BookRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.ResultActions;

import static org.hamcrest.Matchers.containsString;
import static org.hamcrest.Matchers.not;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.flash;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.model;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.redirectedUrl;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.view;

// Tasks 5-8: the Thymeleaf pages
@SpringBootTest
@AutoConfigureMockMvc
class BookPagesTest {

    @Autowired
    private MockMvc mvc;

    @Autowired
    private BookRepository repository;

    @BeforeEach
    void clearDatabase() {
        repository.deleteAll();
    }

    private Book saveBook(String isbn, int pages, boolean available) {
        Book book = new Book();
        book.setTitle("Test book");
        book.setAuthor("Test author");
        book.setIsbn(isbn);
        book.setPages(pages);
        book.setAvailable(available);
        return repository.save(book);
    }

    private ResultActions sendForm(String title, String author, String isbn, String pages) throws Exception {
        return mvc.perform(post("/books")
                .param("title", title)
                .param("author", author)
                .param("isbn", isbn)
                .param("pages", pages));
    }

    @Test
    void emptyListShowsMessage() throws Exception {
        mvc.perform(get("/books"))
                .andExpect(view().name("books"))
                .andExpect(content().string(containsString("There are no books yet")))
                .andExpect(content().string(containsString("Khazar Library")));
    }

    @Test
    void only501PagesOrMoreIsLongRead() throws Exception {
        saveBook("1111111111111", 500, true);
        mvc.perform(get("/books")).andExpect(content().string(not(containsString("Long read"))));

        saveBook("2222222222222", 501, true);
        mvc.perform(get("/books")).andExpect(content().string(containsString("Long read")));
    }

    @Test
    void borrowedBookIsShownAsBorrowed() throws Exception {
        saveBook("1111111111111", 100, false);
        mvc.perform(get("/books"))
                .andExpect(content().string(containsString("Borrowed")))
                .andExpect(content().string(not(containsString("Available"))));
    }

    @Test
    void detailsPageShowsAllFields() throws Exception {
        Book book = saveBook("1111111111111", 321, true);
        mvc.perform(get("/books/" + book.getId()))
                .andExpect(view().name("book-details"))
                .andExpect(content().string(containsString("Test author")))
                .andExpect(content().string(containsString("1111111111111")))
                .andExpect(content().string(containsString("321")));
    }

    @Test
    void emptyFormShowsOneErrorPerField() throws Exception {
        sendForm("", "", "", "")
                .andExpect(status().isOk())
                .andExpect(view().name("book-form"))
                .andExpect(model().errorCount(4));
        assertEquals(0, repository.count());
    }

    @Test
    void emptyPagesIsAFormErrorNotAServerError() throws Exception {
        sendForm("Dune", "Frank Herbert", "9780441172719", "")
                .andExpect(status().isOk())
                .andExpect(content().string(containsString("A book must have at least 1 page")));
    }

    @Test
    void tooBigNumberShowsAFriendlyMessage() throws Exception {
        sendForm("Dune", "Frank Herbert", "9780441172719", "99999999999")
                .andExpect(content().string(containsString("Pages must be a whole number")));
    }

    @Test
    void goodFormSavesAndRedirects() throws Exception {
        sendForm("Dune", "Frank Herbert", "9780441172719", "612")
                .andExpect(redirectedUrl("/books"))
                .andExpect(flash().attribute("message", "The book was saved."));
        assertEquals(1, repository.count());
    }

    @Test
    void sameIsbnShowsAnErrorInTheForm() throws Exception {
        saveBook("9780441172719", 612, true);
        sendForm("Dune", "Frank Herbert", "9780441172719", "612")
                .andExpect(view().name("book-form"))
                .andExpect(content().string(containsString("already exists")));
        assertEquals(1, repository.count());
    }
}
