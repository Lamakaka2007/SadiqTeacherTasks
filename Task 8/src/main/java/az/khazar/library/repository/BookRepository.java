package az.khazar.library.repository;

import az.khazar.library.entity.Book;
import org.springframework.data.jpa.repository.JpaRepository;

// Spring Data writes the implementation: save, findAll, findById ...
public interface BookRepository extends JpaRepository<Book, Long> {

    // Spring builds the SQL query from the method name.
    boolean existsByIsbn(String isbn);
}
