import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.List;

public class Library {
    private final Map<Integer, Book> books = new HashMap<>();

    public void addBook (Book book) {
        if (books.containsKey(book.getId())) {
            throw new IllegalArgumentException("Книга з таким ID вже існує");
        }

        books.put(book.getId(), book);
    }

    public Book findBookById(int id) {
        return books.get(id);
    }

    public void removeBook(int id) {
        if (books.remove(id) == null) {
            throw new IllegalArgumentException("Книгу не знайдено");
        }
    }

    public List<Book> findBooksByAuthor(String author) {
        List<Book> result = new ArrayList<>();

        for (Book book : books.values()) {
            if (book.getAuthor().equalsIgnoreCase(author)) {
                result.add(book);
            }
        }

        return result;
    }
}
