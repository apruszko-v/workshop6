package pl.coderslab.book;


import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import pl.coderslab.service.BookService;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/books")
public class BookController {

    private final BookService service;

    public BookController(BookService service) {
        this.service = service;
    }

    @GetMapping
    public List<Book> all() {
        return service.getBooks();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Book> one(@PathVariable Long id) {
        return service.get(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Book> create(@RequestBody Book book) {
        service.add(book);
        return ResponseEntity.created(URI.create("/books/" + book.getId())).body(book);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Book> update(@PathVariable Long id, @RequestBody Book book) {
        book.setId(id);
        service.update(book);
        return ResponseEntity.ok(book);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}
//dodawanie
//curl -X POST http://localhost:8080/books -H "Content-Type: application/json" -d '{"title":"Clean Code","author":"Robert C. Martin","isbn":"9780132350884","publisher":"Prentice Hall","type":"programming"}'
//curl -X POST http://localhost:8080/books -H "Content-Type: application/json" -d '{"title":"Effective Java","author":"Joshua Bloch","isbn":"9780134685991","publisher":"Addison-Wesley","type":"programming"}'
//curl -X POST http://localhost:8080/books -H "Content-Type: application/json" -d '{"title":"Design Patterns","author":"Erich Gamma, Richard Helm, Ralph Johnson, John Vlissides","isbn":"9780201633610","publisher":"Addison-Wesley","type":"software-engineering"}'
//curl -X POST http://localhost:8080/books -H "Content-Type: application/json" -d '{"title":"Refactoring","author":"Martin Fowler","isbn":"9780134757599","publisher":"Addison-Wesley","type":"programming"}'
//curl -X POST http://localhost:8080/books -H "Content-Type: application/json" -d '{"title":"The Pragmatic Programmer","author":"Andrew Hunt, David Thomas","isbn":"9780135957059","publisher":"Addison-Wesley","type":"software-engineering"}'
//curl -X POST http://localhost:8080/books -H "Content-Type: application/json" -d '{"title":"Clean Architecture","author":"Robert C. Martin","isbn":"9780134494166","publisher":"Pearson","type":"programming"}'

// aktualizacja
//curl -X PUT http://localhost:8080/books/2 -H "Content-Type: application/json" -d '{"title":"Effective Java (3rd Edition, updated)","author":"Joshua Bloch","isbn":"9780134685991","publisher":"Addison-Wesley Professional","type":"programming"}'
//curl -X PUT http://localhost:8080/books/3 -H "Content-Type: application/json" -d '{"title":"Design Patterns (Anniversary Edition)","author":"Erich Gamma, Richard Helm, Ralph Johnson, John Vlissides","isbn":"9780201633610","publisher":"Addison-Wesley","type":"software-engineering"}'
//curl -X PUT http://localhost:8080/books/4 -H "Content-Type: application/json" -d '{"title":"Refactoring (2nd Edition, updated)","author":"Martin Fowler","isbn":"9780134757599","publisher":"Addison-Wesley Professional","type":"programming"}'


//usuwanie
//curl -X DELETE -i  http://localhost:8080/books/5