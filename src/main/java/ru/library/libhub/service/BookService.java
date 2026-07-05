package ru.library.libhub.service;

import ru.library.libhub.model.Book;
import ru.library.libhub.repository.BookRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
@Transactional
public class BookService extends BaseService<Book, Long> {

    private final BookRepository bookRepository;

    public BookService(BookRepository bookRepository) {
        super(bookRepository);
        this.bookRepository = bookRepository;
    }

    public List<Book> findBooksByAuthor(String author) {
        return bookRepository.findByAuthor(author);
    }

    public List<Book> findBooksByTitle(String title) {
        return bookRepository.findByTitleContainingIgnoreCase(title);
    }

    public List<Book> findBooksByYear(Integer year) {
        return bookRepository.findByYear(year);
    }

    public List<Book> findBooksByYearRange(int start, int end) {
        return bookRepository.findByYearBetween(start, end);
    }
}
