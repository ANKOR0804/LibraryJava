import java.util.*;

public class Library {
    private final Map<Integer, Book> books = new HashMap<>();
    private final Map<Integer, Reader> readers = new HashMap<>();
    private final Set<String> emails = new HashSet<>();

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

    public void registerReader(Reader reader) {
        if (readers.containsKey(reader.getId())) {
            throw new IllegalArgumentException("Читач з таким ID вже існує");
        }

        if (emails.contains(reader.getEmail())) {
            throw new IllegalArgumentException("Такий email вже існує");
        }

        readers.put(reader.getId(), reader);
        emails.add(reader.getEmail());
    }

    public Reader findReaderById(int id) {
        return readers.get(id);
    }

    public void removeReader(int id) {
        Reader reader = readers.remove(id);

        if (reader == null) {
            throw new IllegalArgumentException("Читача з таким ID не існує");
        }

        emails.remove(reader.getEmail());
    }

    public List<Reader> getAllReaders() {
        return new ArrayList<>(readers.values());
    }
}
