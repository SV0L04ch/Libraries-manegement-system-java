package ru.library.libhub.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalTime;

@Setter
@Getter
@Entity
public class Schedule {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @ManyToOne
    @JoinColumn(name = "library_id")
    private Library library;
    private String dayOfWeek;
    private LocalTime openingTime;
    private LocalTime closingTime;

    public Schedule() {}
    public Schedule(Library library, String dayOfWeek, LocalTime openingTime, LocalTime closingTime) {
        this.library = library;
        this.dayOfWeek = dayOfWeek;
        this.openingTime = openingTime;
        this.closingTime = closingTime;
    }

}
