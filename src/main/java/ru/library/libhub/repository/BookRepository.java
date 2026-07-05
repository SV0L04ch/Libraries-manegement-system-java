package ru.library.libhub.repository;

import ru.library.libhub.model.Book;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface BookRepository extends JpaRepository<Book, Long> {

    List<Book> findByAuthor(String author);
    List<Book> findByTitleContainingIgnoreCase(String title);
    List<Book> findByYear(Integer year);
    List<Book> findByYearBetween(int startYear, int endYear);
}
