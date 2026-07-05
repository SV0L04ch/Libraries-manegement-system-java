package ru.library.libhub.repository;

import ru.library.libhub.model.Loan;
import org.springframework.data.jpa.repository.JpaRepository;
import ru.library.libhub.model.Reader;

import java.util.List;

public interface LoanRepository extends JpaRepository<Loan, Long> {
    List<Loan> findByReader(Reader reader);
    List<Loan> findByReturnDateIsNull();
}

