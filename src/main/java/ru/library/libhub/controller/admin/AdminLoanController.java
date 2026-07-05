package ru.library.libhub.controller.admin;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import ru.library.libhub.service.BookService;
import ru.library.libhub.service.LibraryService;
import ru.library.libhub.service.LoanService;
import ru.library.libhub.service.ReaderService;

import java.math.BigDecimal;

@Controller
@RequestMapping("/admin/loans")
public class AdminLoanController {
    private final LoanService loanService;
    private final BookService bookService;
    private final ReaderService readerService;
    private final LibraryService libraryService;

    AdminLoanController(LoanService loanService,
                        BookService bookService,
                        ReaderService readerService,
                        LibraryService libraryService){
        this.loanService = loanService;
        this.bookService = bookService;
        this.readerService = readerService;
        this.libraryService = libraryService;
    }

    @GetMapping
    public String listActive(Model model) {
        model.addAttribute("loans", loanService.getActiveLoans());
        return "admin/loans";
    }

    @GetMapping("/issue")
    public String issueForm(Model model) {
        model.addAttribute("books", bookService.findAll());
        model.addAttribute("readers", readerService.findAll());
        model.addAttribute("libraries", libraryService.findAll());
        return "admin/loan-form";
    }

    @PostMapping("/issue")
    public String issue(@RequestParam Long bookId, @RequestParam Long readerId,
                        @RequestParam Long libraryId, @RequestParam(required = false) BigDecimal advance) {
        loanService.issueBook(bookId, readerId, libraryId, advance);
        return "redirect:/admin/loans";
    }

    @GetMapping("/return/{id}")
    public String returnBook(@PathVariable Long id) {
        loanService.returnBook(id);
        return "redirect:/admin/loans";
    }
}
