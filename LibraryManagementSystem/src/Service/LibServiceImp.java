package Service;
import Model.Book;
import Repository.BookRepo;
import exception.BookNotFoundExcpt;

public class LibServiceImp implements LibService {

    private BookRepo repository;
    //Dependency Injection
    public LibServiceImp(BookRepo respository){
        this.repository=respository;
    }
    @Override
    public void addBook(Book book) {
        repository.save(book);
    }

    @Override
    public void viewBook() {
        repository.findAll();

    }

    @Override
    public void borrowBook(int id) throws BookNotFoundExcpt{

        Book book=repository.findById(id);

        if(book==null){
            throw new BookNotFoundExcpt("Book not Found");
        }

        if(book.isIssued()){
            System.out.println("Book Already issued");
            return;
        }
        book.setIssued(true);

        System.out.println("Book Borrowed");

    }

    @Override
    public void returnBook(int id) throws BookNotFoundExcpt {

        Book book = repository.findById(id);
        if(book==null){
            throw new BookNotFoundExcpt("Book not Found");
        }

        book.setIssued(false);

        System.out.println("Book Returned");


    }
}
