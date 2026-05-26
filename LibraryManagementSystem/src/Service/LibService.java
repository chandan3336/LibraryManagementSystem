package Service;

import Model.Book;
import exception.BookNotFoundExcpt;

public interface LibService {
    void addBook(Book book);
    void viewBook();
    void borrowBook(int id) throws BookNotFoundExcpt;
    void returnBook(int id) throws BookNotFoundExcpt;

}
