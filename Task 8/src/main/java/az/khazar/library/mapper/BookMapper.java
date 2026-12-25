package az.khazar.library.mapper;

import az.khazar.library.dto.BookDetails;
import az.khazar.library.dto.BookResponse;
import az.khazar.library.dto.CreateBookRequest;
import az.khazar.library.entity.Book;
import org.springframework.stereotype.Component;

// Converts between the entity (database) and the DTOs (outside world).
@Component
public class BookMapper {

    public Book toEntity(CreateBookRequest request) {
        Book book = new Book();
        book.setTitle(request.title());
        book.setAuthor(request.author());
        book.setIsbn(request.isbn());
        book.setPages(request.pages());
        book.setAvailable(true); // a new book is always available
        return book;
    }

    public BookResponse toResponse(Book book) {
        return new BookResponse(
                book.getId(),
                book.getTitle(),
                book.getAuthor(),
                book.isAvailable());
    }

    public BookDetails toDetails(Book book) {
        return new BookDetails(
                book.getId(),
                book.getTitle(),
                book.getAuthor(),
                book.getIsbn(),
                book.getPages(),
                book.isAvailable());
    }
}
