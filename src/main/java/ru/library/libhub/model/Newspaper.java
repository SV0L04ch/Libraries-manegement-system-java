package ru.library.libhub.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Setter
@Getter
@Entity
public class Newspaper extends Publication {
    private LocalDate publicationDate;
    private String language;
    private Integer circulation;

    public Newspaper() {}

    public Newspaper(String title, Integer year, LocalDate publicationDate, String language, Integer circulation) {
        super(title, year);
        this.publicationDate = publicationDate;
        this.language = language;
        this.circulation = circulation;
    }
}
