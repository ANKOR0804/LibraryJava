import java.util.*;

public class Library {
    private final Map<Integer, Book> books = new HashMap<>();
    private final Map<Integer, Reader> readers = new HashMap<>();
    private final Map<Integer, Integer> borrowedBooks = new HashMap<>();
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
        if (borrowedBooks.containsKey(id)) {
            throw new IllegalArgumentException("Книга вже видана");
        }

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
        if (borrowedBooks.containsValue(id)) {
            throw new IllegalArgumentException("Читач не повернув усі книги");
        }

        Reader reader = readers.remove(id);

        if (reader == null) {
            throw new IllegalArgumentException("Читача з таким ID не існує");
        }

        emails.remove(reader.getEmail());
    }

    public List<Reader> getAllReaders() {
        return new ArrayList<>(readers.values());
    }

    public void borrowBook(int bookId, int readerId) {
        if (!books.containsKey(bookId)) {
            throw new IllegalArgumentException("Книгу не знайдено");
        }

        if (!readers.containsKey(readerId)) {
            throw new IllegalArgumentException("Читача не знайдено");
        }

        if (borrowedBooks.containsKey(bookId)) {
            throw new IllegalArgumentException("Книга вже видана");
        }

        int count = 0;

        for (int id : borrowedBooks.values()) {
            if (id == readerId) {
                count++;
            }
        }

        if (count >= 3) {
            throw new IllegalArgumentException("Вже видано 3 книги");
        }

        borrowedBooks.put(bookId, readerId);
    }

    public void returnBook(int bookId, int readerId) {
        if (!books.containsKey(bookId)) {
            throw new IllegalArgumentException("Книгу не знайдено");
        }

        if (!readers.containsKey(readerId)) {
            throw new IllegalArgumentException("Читача не знайдено");
        }

        if (!borrowedBooks.containsKey(bookId)) {
            throw new IllegalArgumentException("Книга не була видана");
        }

        int borrowerId = borrowedBooks.get(bookId);

        if (borrowerId != readerId) {
            throw new IllegalArgumentException("Книга не ваша");
        }

        borrowedBooks.remove(bookId);
    }

    public List<Book> getAvailableBooks() {
        List<Book> result = new ArrayList<>();

        for (Book book : books.values()) {
            if (!borrowedBooks.containsKey(book.getId())) {
                result.add(book);
            }
        }

        return result;
    }
}
