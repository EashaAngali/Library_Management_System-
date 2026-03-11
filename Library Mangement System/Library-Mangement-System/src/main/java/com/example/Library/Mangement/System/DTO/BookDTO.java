package com.example.Library.Mangement.System.DTO;

import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class BookDTO {
    private Long Book_id;
    private String Book_Name;
    private String Author;
    private long Quantity;


    public BookDTO(String author, String bookName, long quantity) {
        this.Author = author;
        this.Book_Name = bookName;
        this.Quantity = quantity;
    }
}
