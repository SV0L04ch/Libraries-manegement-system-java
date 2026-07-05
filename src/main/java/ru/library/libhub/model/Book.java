package ru.library.libhub.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
@Entity
public class Book extends Publication {
    private String author;
    private Integer quantity;
    private Integer bookCode;

    public Book() {}
    public Book(String title, Integer year, String author, Integer quantity, Integer bookCode) {
        super(title, year);
        this.author = author;
        this.quantity = quantity;
        this.bookCode = bookCode;
    }
}
