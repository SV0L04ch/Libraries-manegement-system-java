package ru.library.libhub.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
@Entity
public class Staff {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String fullName;
    private String position;
    private String email;
    @ManyToOne
    @JoinColumn(name = "library_id")
    private Library library;

    public Staff() {}
    public Staff(String fullName, String position, String email, Library library) {
        this.fullName = fullName;
        this.position = position;
        this.email = email;
        this.library = library;
    }

}
