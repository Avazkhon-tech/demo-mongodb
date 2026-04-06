package uz.avazxon.demomongodb.book.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import uz.avazxon.demomongodb.book.api.dto.BookCreateRequest;
import uz.avazxon.demomongodb.book.api.dto.BookUpdateRequest;
import uz.avazxon.demomongodb.book.domain.BookDocument;
import uz.avazxon.demomongodb.book.repository.BookRepository;
import uz.avazxon.demomongodb.common.exception.DuplicateResourceException;
import uz.avazxon.demomongodb.common.exception.ResourceNotFoundException;

import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class BookServiceImplTest {

    @Mock
    private BookRepository bookRepository;

    @InjectMocks
    private BookServiceImpl bookService;

    @Test
    void createShouldThrowWhenIsbnAlreadyExists() {
        BookCreateRequest request = new BookCreateRequest("978-0132350884", "Clean Code", "Uncle Bob", 2008, List.of("java"));
        when(bookRepository.existsByIsbnIgnoreCase(request.getIsbn())).thenReturn(true);

        assertThatThrownBy(() -> bookService.create(request))
                .isInstanceOf(DuplicateResourceException.class)
                .hasMessageContaining("ISBN already exists");

        verify(bookRepository, never()).save(any(BookDocument.class));
    }

    @Test
    void findAllShouldReturnMappedPage() {
        BookDocument book = new BookDocument();
        book.setId("book-1");
        book.setIsbn("978-0132350884");
        book.setTitle("Clean Code");
        book.setAuthor("Robert C. Martin");
        book.setPublishedYear(2008);
        book.setTags(List.of("software"));

        when(bookRepository.findAll(PageRequest.of(0, 10)))
                .thenReturn(new PageImpl<>(List.of(book), PageRequest.of(0, 10), 1));

        var result = bookService.findAll(null, PageRequest.of(0, 10));

        assertThat(result.getTotalElements()).isEqualTo(1);
        assertThat(result.getContent().get(0).getTitle()).isEqualTo("Clean Code");
    }

    @Test
    void deleteShouldThrowWhenBookMissing() {
        when(bookRepository.findById("missing")).thenReturn(Optional.empty());

        assertThatThrownBy(() -> bookService.delete("missing"))
                .isInstanceOf(ResourceNotFoundException.class)
                .hasMessageContaining("Book not found");
    }

    @Test
    void updateShouldPersistChanges() {
        BookDocument existing = new BookDocument();
        existing.setId("book-1");
        existing.setIsbn("978-0132350884");
        existing.setTitle("Clean Code");
        existing.setAuthor("Robert C. Martin");
        existing.setPublishedYear(2008);

        BookUpdateRequest request = new BookUpdateRequest(
                "978-1617297571",
                "Spring in Action",
                "Craig Walls",
                2022,
                List.of("spring")
        );

        when(bookRepository.findById("book-1")).thenReturn(Optional.of(existing));
        when(bookRepository.existsByIsbnIgnoreCase("978-1617297571")).thenReturn(false);
        when(bookRepository.save(existing)).thenReturn(existing);

        var response = bookService.update("book-1", request);

        assertThat(response.getTitle()).isEqualTo("Spring in Action");
        assertThat(existing.getTags()).containsExactly("spring");
    }
}


