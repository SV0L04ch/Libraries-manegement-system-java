package ru.library.libhub.controller.admin;

import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import ru.library.libhub.model.Book;
import ru.library.libhub.model.Genre;
import ru.library.libhub.service.BookService;
import ru.library.libhub.service.GenreService;
import ru.library.libhub.service.PublisherService;
import ru.library.libhub.service.SubjectService;

import java.util.List;

@Controller
@RequestMapping("/admin/books")
public class AdminBookController {

    private final BookService bookService;
    private final PublisherService publisherService;
    private final SubjectService subjectService;
    private final GenreService genreService;

    public AdminBookController(BookService bookService,
                               PublisherService publisherService,
                               SubjectService subjectService,
                               GenreService genreService) {
        this.bookService = bookService;
        this.publisherService = publisherService;
        this.subjectService = subjectService;
        this.genreService = genreService;
    }

    private void checkAdmin(HttpSession session) {
        if (session.getAttribute("admin") == null) {
            throw new RuntimeException("Unauthorized");
        }
    }

    @GetMapping
    public String list(Model model, HttpSession session) {
        checkAdmin(session);
        model.addAttribute("books", bookService.findAll());
        return "admin/books";
    }

    @GetMapping("/add")
    public String addForm(Model model, HttpSession session) {
        checkAdmin(session);
        model.addAttribute("book", new Book());
        model.addAttribute("publishers", publisherService.findAll());
        model.addAttribute("subjects", subjectService.findAll());
        model.addAttribute("genres", genreService.findAll());
        return "admin/book-form";
    }

    @PostMapping("/add")
    public String add(@RequestParam String title,
                      @RequestParam String author,
                      @RequestParam Integer year,
                      @RequestParam Integer quantity,
                      @RequestParam(required = false) Long publisherId,
                      @RequestParam(required = false) Long subjectId,
                      @RequestParam(required = false) List<Long> genreIds,
                      HttpSession session) {
        checkAdmin(session);
        Book book = new Book();
        book.setTitle(title);
        book.setAuthor(author);
        book.setYear(year);
        book.setQuantity(quantity);
        if (publisherId != null) {
            publisherService.findById(publisherId).ifPresent(book::setPublisher);
        }
        if (subjectId != null) {
            subjectService.findById(subjectId).ifPresent(book::setSubject);
        }
        if (genreIds != null && !genreIds.isEmpty()) {
            List<Genre> genres = genreService.findAllById(genreIds);
            book.setGenres(genres);
        }
        bookService.save(book);
        return "redirect:/admin/books";
    }

    @GetMapping("/edit/{id}")
    public String editForm(@PathVariable Long id, Model model, HttpSession session) {
        checkAdmin(session);
        Book book = bookService.findById(id).orElseThrow(() -> new RuntimeException("Book not found"));
        model.addAttribute("book", book);
        model.addAttribute("publishers", publisherService.findAll());
        model.addAttribute("subjects", subjectService.findAll());
        model.addAttribute("genres", genreService.findAll());
        return "admin/book-form";
    }

    @PostMapping("/edit/{id}")
    public String update(@PathVariable Long id,
                         @RequestParam String title,
                         @RequestParam String author,
                         @RequestParam Integer year,
                         @RequestParam Integer quantity,
                         @RequestParam(required = false) Long publisherId,
                         @RequestParam(required = false) Long subjectId,
                         @RequestParam(required = false) List<Long> genreIds,
                         HttpSession session) {
        checkAdmin(session);
        Book book = bookService.findById(id).orElseThrow(() -> new RuntimeException("Book not found"));
        book.setTitle(title);
        book.setAuthor(author);
        book.setYear(year);
        book.setQuantity(quantity);
        if (publisherId != null) {
            publisherService.findById(publisherId).ifPresent(book::setPublisher);
        } else {
            book.setPublisher(null);
        }
        if (subjectId != null) {
            subjectService.findById(subjectId).ifPresent(book::setSubject);
        } else {
            book.setSubject(null);
        }
        if (genreIds != null && !genreIds.isEmpty()) {
            List<Genre> genres = genreService.findAllById(genreIds);
            book.setGenres(genres);
        } else {
            book.getGenres().clear();
        }
        bookService.save(book);
        return "redirect:/admin/books";
    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Long id, HttpSession session) {
        checkAdmin(session);
        bookService.deleteById(id);
        return "redirect:/admin/books";
    }
}
