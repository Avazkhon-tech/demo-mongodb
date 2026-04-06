package uz.avazxon.demomongodb.config;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import uz.avazxon.demomongodb.book.domain.BookDocument;
import uz.avazxon.demomongodb.book.repository.BookRepository;

import java.util.List;

@Component
public class DemoDataInitializer implements CommandLineRunner {

    private final BookRepository bookRepository;

    public DemoDataInitializer(BookRepository bookRepository) {
        this.bookRepository = bookRepository;
    }

    @Override
    public void run(String... args) {
        if (bookRepository.count() > 0) {
            return;
        }

        BookDocument cleanCode = new BookDocument();
        cleanCode.setIsbn("978-0132350884");
        cleanCode.setTitle("Clean Code");
        cleanCode.setAuthor("Robert C. Martin");
        cleanCode.setPublishedYear(2008);
        cleanCode.setTags(List.of("software", "clean-code", "engineering"));

        BookDocument springInAction = new BookDocument();
        springInAction.setIsbn("978-1617297571");
        springInAction.setTitle("Spring in Action");
        springInAction.setAuthor("Craig Walls");
        springInAction.setPublishedYear(2022);
        springInAction.setTags(List.of("spring", "java", "backend"));

        bookRepository.saveAll(List.of(cleanCode, springInAction));
    }
}

