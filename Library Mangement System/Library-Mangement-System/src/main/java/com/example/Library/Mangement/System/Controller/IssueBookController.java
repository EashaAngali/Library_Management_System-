package com.example.Library.Mangement.System.Controller;

import com.example.Library.Mangement.System.DTO.issuebookDto;
import com.example.Library.Mangement.System.Service.IssueBookImpl;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.jspecify.annotations.Nullable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/issueBook")
@RequiredArgsConstructor

public class IssueBookController {
    private final IssueBookImpl IssueBook;
    @GetMapping
    public ResponseEntity<List<issuebookDto>> GetData(){

        return ResponseEntity.ok(IssueBook.GetAllData());
    }
    @PostMapping
    public ResponseEntity<issuebookDto> IssueBook(@RequestBody issuebookDto issuebookdto){
        return ResponseEntity.status(HttpStatus.CREATED).body(IssueBook.issuebook(issuebookdto));
    }
    @PatchMapping
    public ResponseEntity<issuebookDto> AddReturnDate(@PathVariable long id,@RequestParam String feild,@RequestParam String value){
        return ResponseEntity.ok(IssueBook.addReturnDate(id,feild,value));
    }
    @GetMapping("/{id}")
    public ResponseEntity<issuebookDto> GetDatabyid(@PathVariable long id){

        return ResponseEntity.ok(IssueBook.GetData(id));
    }

}
