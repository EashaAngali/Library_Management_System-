package com.example.Library.Mangement.System.Controller;

import com.example.Library.Mangement.System.DTO.BookDTO;
import com.example.Library.Mangement.System.Service.LibraryService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/library")
public class BookController {
    private final LibraryService libraryService;
    @GetMapping
    public ResponseEntity<List<BookDTO>> GetAllBooks(){
        return ResponseEntity.ok(libraryService.getBooks());
    }
    @GetMapping("/{Id}")
    public ResponseEntity<BookDTO> GetStudentById(@PathVariable long Id){
        return ResponseEntity.ok(libraryService.getStudentbyid(Id));
    }
    @PostMapping
    public ResponseEntity<BookDTO> AddBooks(@RequestBody BookDTO bookDTO){
        return ResponseEntity.status(HttpStatus.CREATED).body(libraryService.AddnewBook(bookDTO));
    }
    @DeleteMapping("/{Id}")
    public ResponseEntity<String> DeleteBooks(@PathVariable long Id){
        String message=libraryService.DeleteBook(Id);
        if (message.equals("Book with this Id Not found")) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(message);
        }
        return ResponseEntity.ok(message);
    }
    @PutMapping("/{Id}")
    public ResponseEntity<BookDTO> UpdateBook(@PathVariable long Id, @RequestBody BookDTO bookDTO){
        return ResponseEntity.ok(libraryService.UpdateBooks(Id,bookDTO));
    }
    @PatchMapping("/{Id}")
    public ResponseEntity<BookDTO> UpdateSpecific(@PathVariable long id, String field,String value){
        return ResponseEntity.ok(libraryService.updatespecificbook(id,field, value));
    }

}
