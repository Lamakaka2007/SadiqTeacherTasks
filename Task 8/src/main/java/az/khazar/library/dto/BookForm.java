package az.khazar.library.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

// The object behind the HTML form. It is a class, not a record,
// because Spring creates an empty form first and then calls the setters.
public class BookForm {

    @NotBlank(message = "Title is required")
    @Size(max = 200, message = "Title is too long")
    private String title;

    @NotBlank(message = "Author is required")
    @Size(max = 255, message = "Author is too long")
    private String author;

    @NotNull(message = "ISBN must have 13 digits")
    @Pattern(regexp = "\\d{13}", message = "ISBN must have 13 digits")
    private String isbn;

    // Integer, not int: an empty input becomes null.
    // @Min ignores null, so @NotNull is needed too.
    @NotNull(message = "A book must have at least 1 page")
    @Min(value = 1, message = "A book must have at least 1 page")
    private Integer pages;

    // The service works with CreateBookRequest, so the form can turn itself into one.
    public CreateBookRequest toRequest() {
        return new CreateBookRequest(title, author, isbn, pages);
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public String getIsbn() {
        return isbn;
    }

    public void setIsbn(String isbn) {
        this.isbn = isbn;
    }

    public Integer getPages() {
        return pages;
    }

    public void setPages(Integer pages) {
        this.pages = pages;
    }
}
