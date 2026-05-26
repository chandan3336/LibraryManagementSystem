package Repository;
import Model.Book;

import java.util.HashMap;

public class BookRepoImp implements BookRepo {

    HashMap<Integer, Book> books=new HashMap<>();

    @Override
    public void save(Book book) {
        books.put(book.getId(),book);
        System.out.println("Book Saved");
    }

    @Override
    public Book findById(int id) {

        return books.get(id);
    }

    @Override
    public void findAll() {
        books.values().forEach(System.out::println);
    }

    @Override
    public void delete(int id) {
        books.remove(id);
        System.out.println("Book Deleted");
    }
}
