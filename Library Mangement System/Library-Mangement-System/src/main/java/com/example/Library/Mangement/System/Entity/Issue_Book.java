package com.example.Library.Mangement.System.Entity;

import jakarta.persistence.*;
import lombok.Data;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDate;

@Data
@Entity
public class Issue_Book {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String Person_name;
    private String Book_name;
    private String Author;
    @CreationTimestamp
    private LocalDate Issue_Date;
    private String Return_Date;

    @ManyToOne()
    @JoinColumn(nullable = false, name = "Book_id")
    private Book book;

}
