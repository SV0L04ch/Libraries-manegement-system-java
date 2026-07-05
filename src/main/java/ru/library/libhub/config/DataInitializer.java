package ru.library.libhub.config;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import ru.library.libhub.model.*;
import ru.library.libhub.service.*;

import java.time.LocalDate;

@Component
public class DataInitializer implements CommandLineRunner {

    private final BookService bookService;
    private final MagazineService magazineService;
    private final NewspaperService newspaperService;
    private final PublisherService publisherService;
    private final SubjectService subjectService;
    private final GenreService genreService;
    private final LibraryService libraryService;
    private final ReaderService readerService;
    private final LibraryCardService libraryCardService;

    public DataInitializer(BookService bookService, MagazineService magazineService,
                           NewspaperService newspaperService, PublisherService publisherService,
                           SubjectService subjectService, GenreService genreService,
                           LibraryService libraryService, ReaderService readerService, LibraryCardService libraryCardService) {
        this.bookService = bookService;
        this.magazineService = magazineService;
        this.newspaperService = newspaperService;
        this.publisherService = publisherService;
        this.subjectService = subjectService;
        this.genreService = genreService;
        this.libraryService = libraryService;
        this.readerService = readerService;
        this.libraryCardService = libraryCardService;
    }

    @Override
    public void run(String... args) throws Exception {
        if (publisherService.findAll().isEmpty()) {
            // Создаём издательства
            Publisher ast = publisherService.save(new Publisher("АСТ", "Москва"));
            Publisher eksmo = publisherService.save(new Publisher("Эксмо", "Москва"));

            // Создаём тематики
            Subject fiction = subjectService.save(new Subject("Художественная литература"));
            Subject science = subjectService.save(new Subject("Научная литература"));

            // Создаём жанры
            Genre fantasy = genreService.save(new Genre("Фантастика"));
            Genre detective = genreService.save(new Genre("Детектив"));

            // Создаём книги
            Book book1 = new Book();
            book1.setTitle("Война и мир");
            book1.setAuthor("Лев Толстой");
            book1.setYear(1869);
            book1.setQuantity(5);
            book1.setPublisher(ast);
            book1.setSubject(fiction);
            book1.getGenres().add(detective);
            bookService.save(book1);

            Book book2 = new Book();
            book2.setTitle("1984");
            book2.setAuthor("Джордж Оруэлл");
            book2.setYear(1949);
            book2.setQuantity(3);
            book2.setPublisher(eksmo);
            book2.setSubject(science);
            book2.getGenres().add(fantasy);
            bookService.save(book2);

            // Создаём журналы
            Magazine mag1 = new Magazine();
            mag1.setTitle("Наука и жизнь");
            mag1.setYear(2024);
            mag1.setIssueNumber(5);
            mag1.setMonth("Май");
            mag1.setEditor("Петров И.И.");
            mag1.setPublisher(ast);
            magazineService.save(mag1);

            // Создаём газеты
            Newspaper news1 = new Newspaper();
            news1.setTitle("Известия");
            news1.setYear(2024);
            news1.setPublicationDate(LocalDate.now());
            news1.setLanguage("Русский");
            news1.setCirculation(50000);
            newspaperService.save(news1);

            // Создаём библиотеку
            Library lib = libraryService.save(new Library("Центральная библиотека", "ул. Пушкина, 10", "+7 (123) 456-78-90"));

            // Создаём читателя
            Reader reader = readerService.save(new Reader("Иванов Иван Иванович", "г. Ижевск, ул. Ленина, 5", "+7 (987) 654-32-10"));

            // Создаём читательский билет для этого читателя
            LibraryCard card = new LibraryCard();
            card.setCardNumber("LIB-001");
            card.setReader(reader);
            card.setIssuedDate(LocalDate.now());
            card.setExpiryDate(LocalDate.now().plusYears(1));
            libraryCardService.save(card);
        }
    }
}
