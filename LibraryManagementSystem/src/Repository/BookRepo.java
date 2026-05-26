package Repository;
import Model.Book;
public interface BookRepo {
    void save(Book book);
    Book findById(int id);
    void findAll();
    void delete(int id);
}
