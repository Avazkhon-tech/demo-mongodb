package uz.avazxon.demomongodb.book.api.dto;

import java.time.Instant;
import java.util.List;

public class BookResponse {

    private final String id;
    private final String isbn;
    private final String title;
    private final String author;
    private final Integer publishedYear;
    private final List<String> tags;
    private final Instant createdAt;
    private final Instant updatedAt;

    public BookResponse(
            String id,
            String isbn,
            String title,
            String author,
            Integer publishedYear,
            List<String> tags,
            Instant createdAt,
            Instant updatedAt
    ) {
        this.id = id;
        this.isbn = isbn;
        this.title = title;
        this.author = author;
        this.publishedYear = publishedYear;
        this.tags = tags;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }

    public String getId() {
        return id;
    }

    public String getIsbn() {
        return isbn;
    }

    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public Integer getPublishedYear() {
        return publishedYear;
    }

    public List<String> getTags() {
        return tags;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }

    public Instant getUpdatedAt() {
        return updatedAt;
    }
}


