package uz.avazxon.demomongodb.book.service;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import uz.avazxon.demomongodb.book.api.dto.BookCreateRequest;
import uz.avazxon.demomongodb.book.api.dto.BookResponse;
import uz.avazxon.demomongodb.book.api.dto.BookUpdateRequest;

public interface BookService {

    BookResponse create(BookCreateRequest request);

    BookResponse getById(String id);

    Page<BookResponse> findAll(String query, Pageable pageable);

    BookResponse update(String id, BookUpdateRequest request);

    void delete(String id);
}

