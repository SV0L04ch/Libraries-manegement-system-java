package ru.library.libhub.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Setter
@Getter
@Entity
public class Penalty {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @OneToOne
    @JoinColumn(name = "loan_id")
    private Loan loan;
    private BigDecimal dailyRate;
    private Integer daysOverdue;
    private BigDecimal totalAmount;
    private boolean paid;

    public Penalty() {}
    public Penalty(Loan loan, BigDecimal dailyRate, Integer daysOverdue, BigDecimal totalAmount, boolean paid) {
        this.loan = loan;
        this.dailyRate = dailyRate;
        this.daysOverdue = daysOverdue;
        this.totalAmount = totalAmount;
        this.paid = paid;
    }

}
