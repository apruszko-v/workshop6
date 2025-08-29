package pl.coderslab.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import pl.coderslab.book.Book;

@Repository
public interface BookRepository extends JpaRepository<Book, Long> {
}