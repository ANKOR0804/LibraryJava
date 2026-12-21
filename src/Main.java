public class Main {
    public static void main(String[] args) {
        Library library = new Library();

        // 1. Додавання книг
        library.addBook(new Book(1, "1984", "George Orwell", "Dystopia", 1949));
        library.addBook(new Book(2, "Animal Farm", "George Orwell", "Satire", 1945));
        library.addBook(new Book(3, "The Hobbit", "J.R.R. Tolkien", "Fantasy", 1937));
        library.addBook(new Book(4, "Dune", "Frank Herbert", "Science Fiction", 1965));
        library.addBook(new Book(5, "The Shining", "Stephen King", "Horror", 1977));
        library.addBook(new Book(6, "The Lord of the Rings", "J.R.R. Tolkien", "Fantasy", 1954));
        library.addBook(new Book(7, "It", "Stephen King", "Horror", 1986));
        library.addBook(new Book(8, "Foundation", "Isaac Asimov", "Science Fiction", 1951));
        library.addBook(new Book(9, "Brave New World", "Aldous Huxley", "Dystopia", 1932));
        library.addBook(new Book(10, "The Witcher", "Andrzej Sapkowski", "Fantasy", 1993));

        // 2. Реєстрація читачів
        library.registerReader(new Reader(1, "Anton", "anton@example.com"));
        library.registerReader(new Reader(2, "Alex", "alex@example.com"));
        library.registerReader(new Reader(3, "Max", "max@example.com"));
        library.registerReader(new Reader(4, "Anna", "anna@example.com"));
        library.registerReader(new Reader(5, "Olena", "olena@example.com"));

        // 3. Виведення всіх книг
        System.out.println("=== Список всіх книг ===");

        for (Book book : library.getAvailableBooks()) {
            System.out.println(
                    book.getId() + ". " +
                            book.getTitle() + " | " +
                            book.getAuthor() + " | " +
                            book.getGenre() + " | " +
                            book.getPublicationYear()
            );
        }

        // 4. Виведення всіх читачів
        System.out.println("\n=== Список всіх читачів ===");

        for (Reader reader : library.getAllReaders()) {
            System.out.println(
                    reader.getId() + ". " +
                            reader.getName() + " | " +
                            reader.getEmail()
            );
        }

        // 5. Видача книги першому читачу
        System.out.println("\n=== Видача книги ===");

        library.borrowBook(1, 1);
        System.out.println("Книгу 1984 видано читачу Anton");

        // 6. Спроба повторної видачі книги
        System.out.println("\n=== Спроба повторної видачі ===");

        try {
            library.borrowBook(1, 2);
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }

        // 7. Додавання читачів до черги
        System.out.println("\n=== Черга очікування ===");

        library.joinWaitingQueue(1, 2);
        System.out.println("Alex додано до черги");

        library.joinWaitingQueue(1, 3);
        System.out.println("Max додано до черги");

        library.joinWaitingQueue(1, 4);
        System.out.println("Anna додано до черги");

        // 8. Спроба повторного додавання до черги
        System.out.println("\n=== Повторне додавання до черги ===");

        try {
            library.joinWaitingQueue(1, 2);
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }

        // 9. Повернення та автоматична видача
        System.out.println("\n=== Повернення та автоматична видача ===");

        library.returnBook(1, 1);
        System.out.println("Anton повернув книгу 1984");

        System.out.println("Читачі з виданими книгами:");

        for (Reader reader : library.getReadersWithBorrowedBooks()) {
            System.out.println(reader.getName());
        }

        // 10. Перевірка наступного читача в черзі
        library.returnBook(1, 2);
        System.out.println("Alex повернув книгу 1984");

        System.out.println("Читачі з виданими книгами:");

        for (Reader reader : library.getReadersWithBorrowedBooks()) {
            System.out.println(reader.getName());
        }

        // 11. Перевірка обмеження на три книги
        System.out.println("\n=== Обмеження кількості книг ===");

        library.borrowBook(2, 1);
        library.borrowBook(3, 1);
        library.borrowBook(4, 1);

        System.out.println("Anton отримав три книги");

        try {
            library.borrowBook(5, 1);
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }

        // 12. Спроба видалення читача з виданими книгами
        System.out.println("\n=== Спроба видалення читача ===");

        try {
            library.removeReader(1);
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }

        // 13. Спроба видалення виданої книги
        System.out.println("\n=== Спроба видалення виданої книги ===");

        try {
            library.removeBook(1);
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }

        // 14. Пошук книги за ID
        System.out.println("\n=== Пошук книги за ID ===");

        Book foundBook = library.findBookById(4);

        if (foundBook != null) {
            System.out.println(foundBook.getTitle());
        }

        // 15. Пошук читача за ID
        System.out.println("\n=== Пошук читача за ID ===");

        Reader foundReader = library.findReaderById(3);

        if (foundReader != null) {
            System.out.println(foundReader.getName());
        }

        // 16. Пошук книг за автором
        System.out.println("\n=== Книги автора George Orwell ===");

        for (Book book : library.findBooksByAuthor("George Orwell")) {
            System.out.println(book.getTitle());
        }

        // 17. Пошук книг за жанром
        System.out.println("\n=== Книги жанру Fantasy ===");

        for (Book book : library.findBooksByGenre("Fantasy")) {
            System.out.println(book.getTitle());
        }

        // 18. Пошук книг за роком видання
        System.out.println("\n=== Книги за 1945–1954 роки ===");

        for (Book book : library.findBooksByYearRange(1945, 1954)) {
            System.out.println(book.getTitle());
        }

        // 19. Пошук книг за частиною назви
        System.out.println("\n=== Пошук книг за назвою The ===");

        for (Book book : library.findBooksByTitle("The")) {
            System.out.println(book.getTitle());
        }

        // 20. Виведення доступних книг
        System.out.println("\n=== Доступні книги ===");

        for (Book book : library.getAvailableBooks()) {
            System.out.println(book.getTitle());
        }

        // 21. Читачі з виданими книгами
        System.out.println("\n=== Читачі з виданими книгами ===");

        for (Reader reader : library.getReadersWithBorrowedBooks()) {
            System.out.println(reader.getName());
        }

        // 22. Загальна статистика
        System.out.println();
        library.showStatistics();
    }
}