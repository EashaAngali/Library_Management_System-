package com.example.Library.Mangement.System.Service;

import com.example.Library.Mangement.System.DTO.BookDTO;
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

public class LibraryServiceImpl implements LibraryService{
    private final LibraryRepository libraryRepository;
    private final ModelMapper modelMapper;
    private final IssueBookRepository issueBookRepository;


    @Override
    public List<BookDTO> getBooks() {
        List<Book> book = libraryRepository.findAll();
        return book.stream().map(
                book1-> modelMapper.map(
                        book1, BookDTO.class)).toList() ;
    }

    @Override
    public BookDTO AddnewBook(BookDTO bookDTO) {
        Book newbook = modelMapper.map(bookDTO,Book.class);
        Book book=libraryRepository.save(newbook);
        return modelMapper.map(book, BookDTO.class);
    }

    @Override
    public String DeleteBook(long id) {
        if(!libraryRepository.existsById(id)){
                return "Book with this Id Not found";
        }
           libraryRepository.deleteById(id);
        return "Book Deleted Successfully";
    }

    @Override
    public BookDTO UpdateBooks(long id, BookDTO bookDTO) {
        Book book= libraryRepository.findById(id).orElseThrow(
                ()-> new IllegalArgumentException("Book with id="+id+"doesn't exsit")
                );
        modelMapper.map(bookDTO,book);
        libraryRepository.save(book);
        return modelMapper.map(book, BookDTO.class);
    }

    @Override
    public BookDTO getStudentbyid(long id) {
        Book book = libraryRepository.findById(id).orElseThrow(
                ()-> new IllegalArgumentException("Book with this Id"+id+" Does not Exist ")
        );
        return modelMapper.map(book, BookDTO.class);
    }

    @Override
    public BookDTO updatespecificbook(long id, String field, String value) {
         Book book= libraryRepository.findById(id).orElseThrow(
                 ()-> new IllegalArgumentException("Book with this Id"+id+" Does not Exist ")
         );
            switch (field){
                case "Book_Name":
                    book.setBook_Name(value);
                    break;
                case "Author":
                    book.setAuthor(value);
                    break;
                case "Quantity":
                    book.setQuantity(Integer.parseInt(value));
                    break;
                default:
                    System.out.println("Field Not Exist:");
            }

        libraryRepository.save(book);
        return modelMapper.map(book, BookDTO.class);
    }


}
