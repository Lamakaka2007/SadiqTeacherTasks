package az.khazar.library.service;

import az.khazar.library.dto.BookDetails;
import az.khazar.library.dto.BookResponse;
import az.khazar.library.dto.CreateBookRequest;
import az.khazar.library.entity.Book;
import az.khazar.library.exception.BookNotFoundException;
import az.khazar.library.exception.DuplicateIsbnException;
import az.khazar.library.mapper.BookMapper;
import az.khazar.library.repository.BookRepository;
import org.springframework.stereotype.Service;

import java.util.List;

// All the logic is here. Entities never leave this class: controllers get only DTOs.
@Service
public class BookService {

    private final BookRepository repository;
    private final BookMapper mapper;

    public BookService(BookRepository repository, BookMapper mapper) {
        this.repository = repository;
        this.mapper = mapper;
    }

    public BookResponse create(CreateBookRequest request) {
        if (repository.existsByIsbn(request.isbn())) {
            throw new DuplicateIsbnException(request.isbn());
        }
        Book saved = repository.save(mapper.toEntity(request));
        return mapper.toResponse(saved);
    }

    // For the REST API

    public List<BookResponse> findAll() {
        return repository.findAll().stream()
                .map(mapper::toResponse)
                .toList();
    }

    public BookResponse findById(Long id) {
        return mapper.toResponse(getBook(id));
    }

    // For the HTML pages

    public List<BookDetails> findAllDetails() {
        return repository.findAll().stream()
                .map(mapper::toDetails)
                .toList();
    }

    public BookDetails findDetailsById(Long id) {
        return mapper.toDetails(getBook(id));
    }

    private Book getBook(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new BookNotFoundException(id));
    }
}
