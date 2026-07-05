package ru.library.libhub.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Setter
@Getter
@Entity
public class Review {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @ManyToOne
    @JoinColumn(name = "publication_id")
    private Publication publication;
    @ManyToOne
    @JoinColumn(name = "reader_id")
    private Reader reader;
    private Integer rating;
    private String comment;
    private LocalDate createdDate;

    public Review() {}
    public Review(Publication publication, Reader reader, Integer rating, String comment, LocalDate createdDate) {
        this.publication = publication;
        this.reader = reader;
        this.rating = rating;
        this.comment = comment;
        this.createdDate = createdDate;
    }

}
