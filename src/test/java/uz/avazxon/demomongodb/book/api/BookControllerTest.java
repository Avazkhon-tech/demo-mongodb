package uz.avazxon.demomongodb.book.api;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import uz.avazxon.demomongodb.book.api.dto.BookCreateRequest;
import uz.avazxon.demomongodb.book.api.dto.BookResponse;
import uz.avazxon.demomongodb.book.service.BookService;
import uz.avazxon.demomongodb.config.PaginationProperties;

import java.time.Instant;
import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(BookController.class)
class BookControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @MockBean
    private BookService bookService;

    @MockBean
    private PaginationProperties paginationProperties;

    @Test
    void createShouldReturnCreated() throws Exception {
        BookCreateRequest request = new BookCreateRequest("978-0132350884", "Clean Code", "Robert C. Martin", 2008, List.of("clean-code"));
        BookResponse response = new BookResponse(
                "book-1",
                request.getIsbn(),
                request.getTitle(),
                request.getAuthor(),
                request.getPublishedYear(),
                request.getTags(),
                Instant.parse("2026-04-06T10:15:30Z"),
                Instant.parse("2026-04-06T10:15:30Z")
        );

        when(bookService.create(any(BookCreateRequest.class))).thenReturn(response);

        mockMvc.perform(post("/api/v1/books")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value("book-1"))
                .andExpect(jsonPath("$.title").value("Clean Code"));
    }

    @Test
    void listShouldReturnPage() throws Exception {
        when(paginationProperties.getDefaultPageSize()).thenReturn(10);
        when(paginationProperties.getMaxPageSize()).thenReturn(100);

        BookResponse response = new BookResponse(
                "book-1",
                "978-0132350884",
                "Clean Code",
                "Robert C. Martin",
                2008,
                List.of("software"),
                null,
                null
        );

        when(bookService.findAll(any(), any(PageRequest.class)))
                .thenReturn(new PageImpl<>(List.of(response), PageRequest.of(0, 10), 1));

        mockMvc.perform(get("/api/v1/books"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.content[0].title").value("Clean Code"))
                .andExpect(jsonPath("$.totalElements").value(1));
    }
}



