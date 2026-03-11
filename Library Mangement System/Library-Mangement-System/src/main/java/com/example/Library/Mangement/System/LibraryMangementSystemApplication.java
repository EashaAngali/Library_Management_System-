package com.example.Library.Mangement.System;
import com.example.Library.Mangement.System.Controller.BookController;
import com.example.Library.Mangement.System.Controller.IssueBookController;
import com.example.Library.Mangement.System.DTO.BookDTO;
import com.example.Library.Mangement.System.DTO.issuebookDto;
import lombok.RequiredArgsConstructor;
import org.hibernate.boot.archive.scan.spi.*;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;
import java.util.List;
import java.util.Scanner;


@SpringBootApplication
@RequiredArgsConstructor
public class LibraryMangementSystemApplication{

	public static void main(String[] args) {
		ConfigurableApplicationContext context= SpringApplication.run(LibraryMangementSystemApplication.class, args);
        BookController bookController = context.getBean(BookController.class);
        IssueBookController issueBookController = context.getBean(IssueBookController.class);
        Scanner sc = new Scanner(System.in);
       int choice=0;
       while (true){
           System.out.println("1.Issue Book");
           System.out.println("2.Add Book:");
           System.out.println("3.Exit");
           choice =sc.nextInt();
           sc.nextLine();
           switch (choice){
               case 1:
                   int Choice1=0;
                   while (true){
                       System.out.println("1.View Issued Books:");
                       System.out.println("2.Issue Book:");
                       System.out.println("3.Add return Date:");
                       System.out.println("4.Exit");
                       Choice1= sc.nextInt();
                       sc.nextLine();
                       switch (Choice1){
                           case 1:
                               List<issuebookDto> issuebookDtos= issueBookController.GetData().getBody();
                               assert issuebookDtos != null;
                               for (issuebookDto B : issuebookDtos) {
                                   System.out.println(
                                           " ID:" + B.getId() +
                                                   " \nName: " + B.getPerson_name() +
                                                   "\n Book Name: " + B.getBook_name()+
                                                   "\n Author: " + B.getAuthor()+
                                                   "\n Issue_Date: "+ B.getIssue_Date()+
                                                   "\n Return_Date: "+ B.getReturn_Date());
                               }
                               break;
                           case 2:
                               System.out.println("Enter Name of person");
                               String Name = sc.nextLine();
                               System.out.println("Enter Author Name:");
                               String Author = sc.nextLine();
                               System.out.println("Enter Book Name:");
                               String BookName = sc.nextLine();
                               System.out.println("Enter Id");
                               long Book_id = sc.nextInt();
                               sc.nextLine();
                               issuebookDto issuebookdto = new issuebookDto(Name,Author, BookName,Book_id);
                               issuebookDto issuebookDto1 = issueBookController.IssueBook(issuebookdto).getBody();
                               System.out.println("Book Issued" + issuebookDto1);
                               break;
                           case 3:
                               System.out.println("Enter Id");
                               long id = sc.nextInt();
                               sc.nextLine();
                               issuebookDto issuebookdto1 = issueBookController.GetDatabyid(id).getBody();

                               System.out.println("Enter Return Date:");
                               String value = sc.nextLine();

                               issuebookDto issuebookDto2 = issueBookController.AddReturnDate(id,"Return_Date",value).getBody();
                               assert issuebookdto1 != null;
                               assert issuebookDto2 != null;
                               System.out.println(
//                                       " ID:" + issuebookdto1.getId() +
//                                               " \nName: " + issuebookdto1.getPerson_name() +
//                                               "\n Book Name: " + issuebookdto1.getBook_name()+
//                                               "\n Author: " + issuebookdto1.getAuthor()+
//                                               "\n Issue_Date: "+ issuebookdto1.getIssue_Date()+
//                                               "\n Return_Date: "+ issuebookdto1.getReturn_Date()+
//                                                "\n Book_ID: "+issuebookdto1.getBook_id()
                                       issuebookDto2
                                             );
                               break;
                           case 4:
                               System.out.println("Exited");
                               break;
                           default:
                               System.out.println("invalid option");
                       }
                       if(Choice1==4){
                           break;
                       }
                   }
                   break;
               case 2:
                   int Choice=0;
                   while(true){
                       System.out.println("1.View Books:");
                       System.out.println("2.Search Product:");
                       System.out.println("3.Add Books:");
                       System.out.println("4.delete Books:");
                       System.out.println("5.Update Books:");
                       System.out.println("6.Exit");
                       Choice= sc.nextInt();
                       sc.nextLine();
                       switch (Choice) {
                           case 1:
                               List<BookDTO> books = bookController.GetAllBooks().getBody();
                               assert books != null;
                               for (BookDTO b : books) {
                                   System.out.println(
                                           " ID:" + b.getBook_id() +
                                                   " \nAuthor:" + b.getAuthor() +
                                                   "\n Book Name:" + b.getBook_Name() +
                                                   "\n Quantity:" + b.getQuantity());
                               }
                               break;
                           case 2:
                               System.out.println("Enter Id");
                               int id = sc.nextInt();
                               BookDTO bookDTO = bookController.GetStudentById(id).getBody();

                               assert bookDTO != null;
                               System.out.println(
                                       " ID:" + bookDTO.getBook_id() +
                                               " Author:" + bookDTO.getAuthor() +
                                               "\n Book Name" + bookDTO.getBook_Name() +
                                               "\n Quantity" + bookDTO.getQuantity());

                               break;

                           case 3:

                               System.out.println("Enter Author Name:");
                               String Author = sc.nextLine();
                               System.out.println("Enter Book Name:");
                               String BookName = sc.nextLine();
                               System.out.println("Enter Quantity Of the Book:");
                               int Quantity = sc.nextInt();
                               sc.nextLine();
                               BookDTO bookDTO1 = new BookDTO(Author, BookName, Quantity);
                               BookDTO bookDTO2 = bookController.AddBooks(bookDTO1).getBody();
                               System.out.println("Book Added Successfully" + bookDTO2);
                               break;

                           case 4:
                               System.out.println("Enter Id to Delete");
                               int Id = sc.nextInt();
                               sc.nextLine();
                               String book = bookController.DeleteBooks(Id).getBody();
                               break;

                           case 5:
                               System.out.println("Enter ID");
                               int id2 = sc.nextInt();
                               sc.nextLine();
                               BookDTO bookDTO3 = bookController.GetStudentById(id2).getBody();

                               assert bookDTO3 != null;
                               System.out.println(
                                       " ID:" + bookDTO3.getBook_id() +
                                               "\n Author:" + bookDTO3.getAuthor() +
                                               "\n Book Name" + bookDTO3.getBook_Name() +
                                               "\n Quantity" + bookDTO3.getQuantity());

                               int choice1 = 0;
                               while (true) {
                                   System.out.println("""
                                           Choose:
                                            1.Author:
                                            2.Book Name:
                                            3.Quantity:
                                            4.Exit:""");
                                   choice1 = sc.nextInt();
                                   sc.nextLine();
                                   String field = "";
                                   switch (choice1) {
                                       case 1:
                                           field = "Author";
                                           break;
                                       case 2:
                                           field = "Book_Name";
                                           break;
                                       case 3:
                                           field = "Quantity";
                                           break;
                                       case 4:
                                           System.out.println("Exit");
                                           break;
                                       default:
                                           System.out.println("Invalid parameter");
                                           continue;
                                   }
                                   if(choice1 == 4){
                                       break;
                                   }
                                   System.out.println("Enter new Value:");
                                   String value = sc.nextLine();

                                   BookDTO bookDTO4 = bookController.UpdateSpecific(id2, field, value).getBody();
                                   System.out.println("Field updated successfully:" + bookDTO4);

                               }
                               break;
                           case 6:
                               System.out.println("Exited");
                               break;
                           default:
                               System.out.println("Invalid option:");
                       }
                       if(Choice == 6){
                           break;
                       }
                   }
           }
           if(choice==3){
               System.exit(0);
           }
       }
       }
	}
