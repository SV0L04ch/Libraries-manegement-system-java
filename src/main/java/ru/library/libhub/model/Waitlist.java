package ru.library.libhub.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Setter
@Getter
@Entity
public class Waitlist {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @ManyToOne
    @JoinColumn(name = "publication_id")
    private Publication publication;
    @ManyToOne
    @JoinColumn(name = "reader_id")
    private Reader reader;
    private LocalDate requestDate;
    private Integer position;

    public Waitlist() {}
    public Waitlist(Publication publication, Reader reader, LocalDate requestDate, Integer position) {
        this.publication = publication;
        this.reader = reader;
        this.requestDate = requestDate;
        this.position = position;
    }

}
