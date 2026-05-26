package Controller;

import exception.BookNotFoundExcpt;
import Model.Book;
import Service.LibService;

public class LibraryController {
    private LibService service;
    //Dependency Injection
    public LibraryController(LibService service){
        this.service= service;
    }

    public  void addBook(Book book){
        service.addBook(book);
    }

    public  void viewBook(){
        service.viewBook();
    }

    public void borrowBook(int id){
        try{
            service.borrowBook(id);
        } catch (BookNotFoundExcpt e) {
            System.out.println(e.getMessage());
        }
    }

    public void returnBook(int id){
        try{
            service.returnBook(id);
        } catch (BookNotFoundExcpt e) {
            System.out.println(e.getMessage());
        }
    }
}
