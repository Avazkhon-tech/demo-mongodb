package uz.avazxon.demomongodb.book.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.mongodb.repository.MongoRepository;
import uz.avazxon.demomongodb.book.domain.BookDocument;

import java.util.Optional;

public interface BookRepository extends MongoRepository<BookDocument, String> {

    Optional<BookDocument> findByIsbnIgnoreCase(String isbn);

    boolean existsByIsbnIgnoreCase(String isbn);

    Page<BookDocument> findByTitleContainingIgnoreCaseOrAuthorContainingIgnoreCase(String title, String author, Pageable pageable);
}

