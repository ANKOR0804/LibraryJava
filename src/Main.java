public class Main {
    public static void main(String[] args) {
        Library library = new Library();

        // 1. Статистика порожньої бібліотеки
        library.showStatistics();

        library.addBook(new Book(1, "1984", "George Orwell", "Dystopia", 1949));
        library.addBook(new Book(2, "The Hobbit", "J.R.R. Tolkien", "Fantasy", 1937));
        library.addBook(new Book(3, "The Lord of the Rings", "J.R.R. Tolkien", "Fantasy", 1954));
        library.addBook(new Book(4, "Dune", "Frank Herbert", "Science Fiction", 1965));

        library.registerReader(new Reader(1, "Anton", "anton@gmail.com"));
        library.registerReader(new Reader(2, "Alex", "alex@gmail.com"));
        library.registerReader(new Reader(3, "Max", "max@gmail.com"));

        // 2. Статистика до першої видачі
        library.showStatistics();

        // 3. Видача книг
        library.borrowBook(1, 1);
        library.borrowBook(2, 1);
        library.borrowBook(3, 2);

        library.showStatistics();

        // 4. Повторна видача книги
        library.returnBook(1, 1);
        library.borrowBook(1, 2);

        library.showStatistics();

        // 5. Автоматична видача наступному читачу
        library.joinWaitingQueue(1, 3);
        library.returnBook(1, 2);

        library.showStatistics();

        // 6. Видалення найпопулярнішої книги
        library.returnBook(1, 3);
        library.removeBook(1);

        library.showStatistics();
    }
}