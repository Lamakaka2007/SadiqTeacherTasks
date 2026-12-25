package az.khazar.library.dto;

// What the HTML pages show. They also need isbn and pages, which BookResponse does not have.
public record BookDetails(Long id, String title, String author, String isbn, int pages, boolean available) {
}
