package az.khazar.library.dto;

// What the REST API sends back. We decided not to show the isbn.
public record BookResponse(Long id, String title, String author, boolean available) {
}
