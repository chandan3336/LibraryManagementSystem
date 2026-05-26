
import  Controller.LibraryController;
import Model.Book;
import Repository.BookRepoImp;
import Service.LibServiceImp;

public class LMSMAINAPP {

    public static void main(String[] args){
        LibraryController controller=new LibraryController(new LibServiceImp(new BookRepoImp()));

        controller.addBook(new Book(1,"java","james"));
        controller.addBook(new Book(2,"Spring","rod"));
        controller.addBook(new Book(3,"python","py"));

        controller.viewBook();
        controller.borrowBook(1);
        controller.borrowBook(2);
        //controller.returnBook(1);
        controller.returnBook(2);
        controller.viewBook();
    }
}
