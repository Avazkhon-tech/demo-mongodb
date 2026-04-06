package uz.avazxon.demomongodb.book.api.dto;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

import java.util.List;

public class BookUpdateRequest {

    @NotBlank(message = "isbn is required")
    @Pattern(regexp = "^[0-9Xx-]{10,17}$", message = "isbn format is invalid")
    private String isbn;

    @NotBlank(message = "title is required")
    @Size(max = 180, message = "title length must be <= 180")
    private String title;

    @NotBlank(message = "author is required")
    @Size(max = 120, message = "author length must be <= 120")
    private String author;

    @NotNull(message = "publishedYear is required")
    @Min(value = 1450, message = "publishedYear is too old")
    @Max(value = 2100, message = "publishedYear is too far in the future")
    private Integer publishedYear;

    private List<@NotBlank(message = "tag must not be blank") @Size(max = 30, message = "tag length must be <= 30") String> tags;

    public BookUpdateRequest() {
    }

    public BookUpdateRequest(String isbn, String title, String author, Integer publishedYear, List<String> tags) {
        this.isbn = isbn;
        this.title = title;
        this.author = author;
        this.publishedYear = publishedYear;
        this.tags = tags;
    }

    public String getIsbn() {
        return isbn;
    }

    public void setIsbn(String isbn) {
        this.isbn = isbn;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public Integer getPublishedYear() {
        return publishedYear;
    }

    public void setPublishedYear(Integer publishedYear) {
        this.publishedYear = publishedYear;
    }

    public List<String> getTags() {
        return tags;
    }

    public void setTags(List<String> tags) {
        this.tags = tags;
    }
}



