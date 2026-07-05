package ru.library.libhub.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
@Entity
public class Magazine extends Publication {
    private Integer issueNumber;
    @Column(name = "issue_month")
    private String month;
    private String editor;

    public Magazine() {}
    public Magazine(String title, Integer year, Integer issueNumber, String month, String editor) {
        super(title, year);
        this.issueNumber = issueNumber;
        this.month = month;
        this.editor = editor;
    }
}
