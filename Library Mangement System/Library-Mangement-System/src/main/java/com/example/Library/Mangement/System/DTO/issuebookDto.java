package com.example.Library.Mangement.System.DTO;

import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
@Data
@NoArgsConstructor
public class issuebookDto {
    private Long id;
    private String Person_name;
    private String Book_name;
    private String Author;
    private LocalDate Issue_Date;
    private String Return_Date;
    private Long Book_id;

    public issuebookDto(String name, String author, String bookName) {
        this.Person_name=name;
        this.Author=author;
        this.Book_name=bookName;
    }

    public issuebookDto(String name, String author, String bookName, long id) {
        this.Person_name=name;
        this.Author=author;
        this.Book_name=bookName;
        this.Book_id=id;
    }
}
