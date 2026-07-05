package ru.library.libhub.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDate;

@Setter
@Getter
@Entity
public class Fine {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @OneToOne
    @JoinColumn(name = "loan_id")
    private Loan loan;
    private BigDecimal amount;
    private boolean paid;
    private LocalDate issuedDate;

    public Fine() {}
    public Fine(Loan loan, BigDecimal amount, boolean paid, LocalDate issuedDate) {
        this.loan = loan;
        this.amount = amount;
        this.paid = paid;
        this.issuedDate = issuedDate;
    }

}
