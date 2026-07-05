package ru.library.libhub.service;

import jakarta.transaction.Transactional;
import ru.library.libhub.model.Book;
import ru.library.libhub.model.Fine;
import ru.library.libhub.model.Library;
import ru.library.libhub.model.Loan;
import ru.library.libhub.model.Reader;
import ru.library.libhub.repository.LoanRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.List;

@Service
@Transactional
public class LoanService {
    private final LoanRepository loanRepository;
    private final BookService bookService;
    private final ReaderService readerService;
    private final LibraryService libraryService;
    private final FineService fineService;

    public LoanService(LoanRepository loanRepository, BookService bookService,
                       ReaderService readerService, LibraryService libraryService,
                       FineService fineService) {
        this.loanRepository = loanRepository;
        this.bookService = bookService;
        this.readerService = readerService;
        this.libraryService = libraryService;
        this.fineService = fineService;
    }

    public Loan issueBook(Long bookId, Long readerId, Long libraryId, BigDecimal advance) {
        Book book = bookService.findById(bookId).orElseThrow();
        Reader reader = readerService.findById(readerId).orElseThrow();
        Library library = libraryService.findById(libraryId).orElseThrow();
        if (book.getQuantity() <= 0) throw new RuntimeException("Нет экземпляров");
        Loan loan = new Loan();
        loan.setBook(book);
        loan.setReader(reader);
        loan.setLibrary(library);
        loan.setIssueDate(LocalDate.now());
        loan.setAdvance(advance);
        book.setQuantity(book.getQuantity() - 1);
        bookService.save(book);
        return loanRepository.save(loan);
    }

    public Loan returnBook(Long loanId) {
        Loan loan = loanRepository.findById(loanId).orElseThrow();
        loan.setReturnDate(LocalDate.now());
        Book book = loan.getBook();
        book.setQuantity(book.getQuantity() + 1);
        bookService.save(book);

        int loanPeriodDays = 14;
        long daysOverdue = ChronoUnit.DAYS.between(loan.getIssueDate().plusDays(loanPeriodDays), LocalDate.now());
        if (daysOverdue > 0) {
            BigDecimal fineAmount = BigDecimal.valueOf(100 + daysOverdue * 10);
            Fine fine = new Fine(loan, fineAmount, false, LocalDate.now());
            fineService.save(fine);
        }

        return loanRepository.save(loan);
    }

    public List<Loan> getActiveLoans() {
        return loanRepository.findByReturnDateIsNull();
    }

    public List<Loan> getLoansByReader(Long readerId) {
        Reader reader = readerService.findById(readerId).orElseThrow();
        return loanRepository.findByReader(reader);
    }
}
