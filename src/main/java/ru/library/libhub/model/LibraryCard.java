package ru.library.libhub.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Setter
@Getter
@Entity
public class LibraryCard {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String cardNumber;
    @OneToOne
    @JoinColumn(name = "reader_id")
    private Reader reader;
    private LocalDate issuedDate;
    private LocalDate expiryDate;

    public LibraryCard() {}
    public LibraryCard(String cardNumber, Reader reader, LocalDate issuedDate, LocalDate expiryDate) {
        this.cardNumber = cardNumber;
        this.reader = reader;
        this.issuedDate = issuedDate;
        this.expiryDate = expiryDate;
    }

}
