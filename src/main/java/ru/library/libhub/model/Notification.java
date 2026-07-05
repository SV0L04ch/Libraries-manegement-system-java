package ru.library.libhub.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Setter
@Getter
@Entity
public class Notification {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @ManyToOne
    @JoinColumn(name = "reader_id")
    private Reader reader;
    private String message;
    private LocalDate sentDate;
    private boolean isRead;

    public Notification() {}
    public Notification(Reader reader, String message, LocalDate sentDate, boolean isRead) {
        this.reader = reader;
        this.message = message;
        this.sentDate = sentDate;
        this.isRead = isRead;
    }

}
