package com.example.Library.Mangement.System.Service;

import com.example.Library.Mangement.System.DTO.BookDTO;
import com.example.Library.Mangement.System.DTO.issuebookDto;
import org.jspecify.annotations.Nullable;

import java.util.List;

public interface LibraryService {




     List<BookDTO> getBooks();

     BookDTO AddnewBook(BookDTO bookDTO);


  String DeleteBook(long id);

  BookDTO UpdateBooks(long id, BookDTO bookDTO);

  BookDTO getStudentbyid(long id);

   BookDTO updatespecificbook(long id, String field, String value);
}
