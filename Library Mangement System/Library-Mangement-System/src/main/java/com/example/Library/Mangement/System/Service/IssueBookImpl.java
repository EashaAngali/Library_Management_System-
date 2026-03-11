package com.example.Library.Mangement.System.Service;

import com.example.Library.Mangement.System.DTO.issuebookDto;
import com.example.Library.Mangement.System.Entity.Book;
import com.example.Library.Mangement.System.Entity.Issue_Book;
import com.example.Library.Mangement.System.Repository.IssueBookRepository;
import com.example.Library.Mangement.System.Repository.LibraryRepository;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import java.util.List;
@RequiredArgsConstructor
@Service
public class IssueBookImpl implements IssueBook{
private final LibraryRepository libraryRepository;
    private final IssueBookRepository issueBookRepository;
    private final ModelMapper modelMapper;
    @Override
    public List<issuebookDto> GetAllData() {
        List<Issue_Book> issueBook = issueBookRepository.findAll();

        return issueBook.stream().map(
                issueBook1 -> modelMapper.map(issueBook1, issuebookDto.class)).toList();
    }

    @Override
    public issuebookDto issuebook(issuebookDto issuebookdto) {
        if(issuebookdto.getBook_id() == null){
            throw new RuntimeException("BookId cannot be null");
        }
        Book book = libraryRepository.findById(issuebookdto.getBook_id())
                .orElseThrow(() -> new RuntimeException("Book not found"));

        Issue_Book issueBook = new Issue_Book();

        issueBook.setPerson_name(issuebookdto.getPerson_name());
        issueBook.setBook_name(issuebookdto.getBook_name());
        issueBook.setAuthor(issuebookdto.getAuthor());

        issueBook.setBook(book);   // ⭐ foreign key set here

        Issue_Book saved = issueBookRepository.save(issueBook);

        return modelMapper.map(saved, issuebookDto.class);
    }

    @Override
    public issuebookDto addReturnDate(long id, String feild, String value) {
        Issue_Book issueBook = issueBookRepository.findById(id).orElseThrow(
                ()-> new IllegalArgumentException("Book with this Id Not Issued:")
        );
        if(feild.equals("Return_Date")){
            issueBook.setReturn_Date(value);
        }
        issueBookRepository.save(issueBook);
         Issue_Book updated=issueBookRepository.findById(id).orElseThrow(
                 ()-> new IllegalArgumentException("Book with this Id Not Issued:")
         );
        return modelMapper.map(updated, issuebookDto.class);
    }

    @Override
    public issuebookDto GetData(long id) {
        Issue_Book issueBook = issueBookRepository.findById(id).orElseThrow(
                ()-> new IllegalArgumentException("Book with this Id Not Issued:")
        );
        return modelMapper.map(issueBook, issuebookDto.class);
    }


}
