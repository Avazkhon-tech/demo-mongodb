package uz.avazxon.demomongodb.book.service;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;
import uz.avazxon.demomongodb.book.api.dto.BookCreateRequest;
import uz.avazxon.demomongodb.book.api.dto.BookResponse;
import uz.avazxon.demomongodb.book.api.dto.BookUpdateRequest;
import uz.avazxon.demomongodb.book.domain.BookDocument;
import uz.avazxon.demomongodb.book.repository.BookRepository;
import uz.avazxon.demomongodb.common.exception.DuplicateResourceException;
import uz.avazxon.demomongodb.common.exception.ResourceNotFoundException;

import java.util.ArrayList;
import java.util.List;

@Service
public class BookServiceImpl implements BookService {

    private final BookRepository bookRepository;

    public BookServiceImpl(BookRepository bookRepository) {
        this.bookRepository = bookRepository;
    }

    @Override
    public BookResponse create(BookCreateRequest request) {
        if (bookRepository.existsByIsbnIgnoreCase(request.getIsbn())) {
            throw new DuplicateResourceException("Book with this ISBN already exists");
        }

        BookDocument book = new BookDocument();
        apply(book, request.getIsbn(), request.getTitle(), request.getAuthor(), request.getPublishedYear(), request.getTags());

        return toResponse(bookRepository.save(book));
    }

    @Override
    public BookResponse getById(String id) {
        return toResponse(getDocumentById(id));
    }

    @Override
    public Page<BookResponse> findAll(String query, Pageable pageable) {
        Page<BookDocument> page = StringUtils.hasText(query)
                ? bookRepository.findByTitleContainingIgnoreCaseOrAuthorContainingIgnoreCase(query, query, pageable)
                : bookRepository.findAll(pageable);

        return page.map(this::toResponse);
    }

    @Override
    public BookResponse update(String id, BookUpdateRequest request) {
        BookDocument existing = getDocumentById(id);

        boolean isbnChanged = !existing.getIsbn().equalsIgnoreCase(request.getIsbn());
        if (isbnChanged && bookRepository.existsByIsbnIgnoreCase(request.getIsbn())) {
            throw new DuplicateResourceException("Book with this ISBN already exists");
        }

        apply(existing, request.getIsbn(), request.getTitle(), request.getAuthor(), request.getPublishedYear(), request.getTags());

        return toResponse(bookRepository.save(existing));
    }

    @Override
    public void delete(String id) {
        BookDocument existing = getDocumentById(id);
        bookRepository.delete(existing);
    }

    private BookDocument getDocumentById(String id) {
        return bookRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Book not found for id: " + id));
    }

    private void apply(BookDocument target, String isbn, String title, String author, Integer year, List<String> tags) {
        target.setIsbn(isbn.trim());
        target.setTitle(title.trim());
        target.setAuthor(author.trim());
        target.setPublishedYear(year);
        target.setTags(tags == null ? List.of() : new ArrayList<>(tags));
    }

    private BookResponse toResponse(BookDocument source) {
        return new BookResponse(
                source.getId(),
                source.getIsbn(),
                source.getTitle(),
                source.getAuthor(),
                source.getPublishedYear(),
                source.getTags(),
                source.getCreatedAt(),
                source.getUpdatedAt()
        );
    }
}


