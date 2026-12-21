public class Main {
    public static void main(String[] args) {
        Library library = new Library();

        library.addBook(new Book(1, "1984", "George Orwell", "Dystopia", 1949));
        library.addBook(new Book(2, "Animal Farm", "George Orwell", "Satire", 1945));
        library.addBook(new Book(3, "The Hobbit", "J.R.R. Tolkien", "Fantasy", 1937));
        library.addBook(new Book(4, "Dune", "Frank Herbert", "Science Fiction", 1965));
        library.addBook(new Book(5, "The Shining", "Stephen King", "Horror", 1977));
        library.addBook(new Book(6, "The Lord of the Rings", "J.R.R. Tolkien", "Fantasy", 1954));

        library.registerReader(new Reader(1, "Anton", "anton@gmail.com"));
        library.registerReader(new Reader(2, "Alex", "alex@gmail.com"));
        library.registerReader(new Reader(3, "Max", "max@gmail.com"));

        System.out.println("=== Тест 1. Пошук за жанром ===");

        for (Book book : library.findBooksByGenre("fantasy")) {
            System.out.println(book.getTitle());
        }

        System.out.println("\n=== Тест 2. Неіснуючий жанр ===");

        System.out.println(library.findBooksByGenre("Unknown").isEmpty());

        System.out.println("\n=== Тест 3. Пошук за діапазоном років ===");

        for (Book book : library.findBooksByYearRange(1945, 1954)) {
            System.out.println(book.getTitle());
        }

        System.out.println("\n=== Тест 4. Відсутність книг у діапазоні ===");

        System.out.println(library.findBooksByYearRange(2000, 2020).isEmpty());

        System.out.println("\n=== Тест 5. Некоректний діапазон років ===");

        try {
            library.findBooksByYearRange(2000, 1900);
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }

        try {
            library.findBooksByYearRange(-100, 2000);
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }

        System.out.println("\n=== Тест 6. Частковий пошук за назвою ===");

        for (Book book : library.findBooksByTitle("THE")) {
            System.out.println(book.getTitle());
        }

        System.out.println("\n=== Тест 7. Відсутність збігів за назвою ===");

        System.out.println(library.findBooksByTitle("xyz").isEmpty());

        System.out.println("\n=== Тест 8. Некоректна назва ===");

        try {
            library.findBooksByTitle(null);
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }

        try {
            library.findBooksByTitle("");
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }

        try {
            library.findBooksByTitle("   ");
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }

        System.out.println("\n=== Тест 9. Читачі без виданих книг ===");

        System.out.println(library.getReadersWithBorrowedBooks().isEmpty());

        System.out.println("\n=== Тест 10. Читачі з виданими книгами ===");

        library.borrowBook(1, 1);
        library.borrowBook(2, 1);
        library.borrowBook(3, 2);

        for (Reader reader : library.getReadersWithBorrowedBooks()) {
            System.out.println(reader.getName());
        }

        System.out.println("\n=== Тест 11. Пошук виданих книг ===");

        for (Book book : library.findBooksByGenre("Fantasy")) {
            System.out.println(book.getTitle());
        }

        System.out.println("\n=== Тест 12. Читачі після повернення книг ===");

        library.returnBook(1, 1);
        library.returnBook(2, 1);

        for (Reader reader : library.getReadersWithBorrowedBooks()) {
            System.out.println(reader.getName());
        }

        System.out.println("\n=== Тест 13. Повернення всіх книг ===");

        library.returnBook(3, 2);

        System.out.println(library.getReadersWithBorrowedBooks().isEmpty());

        System.out.println("\nТестування завершено");
    }
}