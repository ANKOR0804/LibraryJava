import java.util.*;

public class Library {
    private final Map<Integer, Book> books = new HashMap<>();
    private final Map<Integer, Reader> readers = new HashMap<>();
    private final Map<Integer, Integer> borrowedBooks = new HashMap<>();
    private final Set<String> emails = new HashSet<>();
    private final Map<Integer, Queue<Integer>> waitingQueues = new HashMap<>();
    private final Map<Integer, Integer> bookBorrowCounts = new HashMap<>();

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

        waitingQueues.remove(id);
        bookBorrowCounts.remove(id);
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

    public List<Book> findBooksByGenre(String genre) {
        List<Book> result = new ArrayList<>();

        for (Book book : books.values()) {
            if (book.getGenre().equalsIgnoreCase(genre)) {
                result.add(book);
            }
        }

        return result;
    }

    public List<Book> findBooksByYearRange(int fromYear, int toYear) {
        if (fromYear <= 0 || toYear <= 0 || fromYear > toYear) {
            throw new IllegalArgumentException("Некоректний діапазон років");
        }

        List<Book> result = new ArrayList<>();

        for (Book book : books.values()) {
            if (book.getPublicationYear() >= fromYear && book.getPublicationYear() <= toYear) {
                result.add(book);
            }
        }

        return result;
    }

    public List<Book> findBooksByTitle(String title) {
        if (title == null || title.isBlank()) {
            throw new IllegalArgumentException("Некоректна назва");
        }

        List<Book> result = new ArrayList<>();
        String findTitle = title.toLowerCase();

        for (Book book : books.values()) {
            if (book.getTitle().toLowerCase().contains(findTitle)) {
                result.add(book);
            }
        }

        return result;
    }

    public List<Reader> getReadersWithBorrowedBooks() {
        List<Reader> result = new ArrayList<>();

        Set<Integer> readersId = new HashSet<>(borrowedBooks.values());

        for (Integer readerId : readersId) {
            Reader reader = readers.get(readerId);
            result.add(reader);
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

        for (Queue<Integer> queue : waitingQueues.values()) {
            queue.remove(id);
        }

        waitingQueues.values().removeIf(queue -> queue.isEmpty());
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

        if (countBorrowedBooks(readerId) >= 3) {
            throw new IllegalArgumentException("Вже видано 3 книги");
        }

        borrowedBooks.put(bookId, readerId);
        bookBorrowCounts.put(bookId, bookBorrowCounts.getOrDefault(bookId, 0) + 1);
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

        Queue<Integer> queue = waitingQueues.get(bookId);

        while (queue != null && !queue.isEmpty()) {
            int nextReaderId = queue.peek();

            if (countBorrowedBooks(nextReaderId) < 3) {
                borrowBook(bookId, nextReaderId);
                queue.poll();
                break;
            } else {
                queue.poll();
            }
        }

        if (queue != null && queue.isEmpty()) {
            waitingQueues.remove(bookId);
        }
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

    public void joinWaitingQueue(int bookId, int readerId) {
        if (!books.containsKey(bookId)) {
            throw new IllegalArgumentException("Книгу не знайдено");
        }

        if (!readers.containsKey(readerId)) {
            throw new IllegalArgumentException("Читача не знайдено");
        }

        if (!borrowedBooks.containsKey(bookId)) {
            throw new IllegalArgumentException("Книга доступна для видачі");
        }

        int borrowerId = borrowedBooks.get(bookId);

        if (borrowerId == readerId) {
            throw new IllegalArgumentException("Книга вже у вас");
        }

        if (!waitingQueues.containsKey(bookId)) {
            waitingQueues.put(bookId, new ArrayDeque<>());
        }

        Queue<Integer> queue = waitingQueues.get(bookId);

        if (queue.contains(readerId)) {
            throw new IllegalArgumentException("Читач вже у черзі");
        }

        queue.offer(readerId);
    }

    private int countBorrowedBooks(int readerId) {
        int count = 0;

        for (int id : borrowedBooks.values()) {
            if (id == readerId) {
                count++;
            }
        }

        return count;
    }

    public Map<String, Integer> countBooksByGenre() {
        Map<String, Integer> booksCount = new HashMap<>();

        for (Book book : books.values()) {
            String genre = book.getGenre();
            booksCount.put(genre, booksCount.getOrDefault(genre, 0) + 1);
        }

        return booksCount;
    }

    public Book getMostPopularBook() {
        int maxCount = 0;
        int mostPopularBookId = 0;

        for (Map.Entry<Integer, Integer> entry : bookBorrowCounts.entrySet()) {
            if (maxCount < entry.getValue()) {
                maxCount = entry.getValue();
                mostPopularBookId = entry.getKey();
            }
        }

        return books.get(mostPopularBookId);
    }

    public void showStatistics() {
        System.out.println("=== Статистика бібліотеки ===");

        System.out.println("Всього книг: " + books.size());
        System.out.println("Доступних книг: " + (books.size() - borrowedBooks.size()));
        System.out.println("Виданих книг: " + borrowedBooks.size());
        System.out.println("Зареєстрованих читачів: " + readers.size());
        System.out.println("Читачів з виданими книгами: " + getReadersWithBorrowedBooks().size());

        int totalBorrows = 0;
        for (Integer count : bookBorrowCounts.values()) {
            totalBorrows += count;
        }

        System.out.println("Всього видач наявних книг: " + totalBorrows);
        System.out.println("\nКількість книг за жанрами:");

        Map<String, Integer> countsByGenre = countBooksByGenre();
        for (Map.Entry<String, Integer> entry : countsByGenre.entrySet()) {
            System.out.println(entry.getKey() + ": " + entry.getValue());
        }

        Book mostPopularBook = getMostPopularBook();

        if (mostPopularBook != null) {
            System.out.println("\nНайпопулярніша книга: " + mostPopularBook.getTitle());
            System.out.println("Кількість видач: " + bookBorrowCounts.get(mostPopularBook.getId()));
        } else {
            System.out.println("\nЖодна книга ще не видавалася.");
        }
    }
}
