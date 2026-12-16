public class Main {
    public static void main(String[] args) {
        Library library = new Library();

        // Додавання книг
        library.addBook(new Book(1, "1984", "George Orwell", "Novel", 1949));
        library.addBook(new Book(2, "Animal Farm", "George Orwell", "Satire", 1945));
        library.addBook(new Book(3, "The Hobbit", "J.R.R. Tolkien", "Fantasy", 1937));
        library.addBook(new Book(4, "Dune", "Frank Herbert", "Science Fiction", 1965));

        // Реєстрація читачів
        library.registerReader(new Reader(1, "Anton", "anton@gmail.com"));
        library.registerReader(new Reader(2, "Alex", "alex@gmail.com"));

        // Видача книги
        library.borrowBook(1, 1);
        System.out.println("Книгу №1 видано читачу №1");

        // Спроба видати вже видану книгу
        try {
            library.borrowBook(1, 2);
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }

        // Видача ще двох книг
        library.borrowBook(2, 1);
        library.borrowBook(3, 1);
        System.out.println("Читач №1 отримав три книги");

        // Перевірка ліміту книг
        try {
            library.borrowBook(4, 1);
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }

        // Спроба видалити читача
        try {
            library.removeReader(1);
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }

        // Спроба видалити видану книгу
        try {
            library.removeBook(1);
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }

        // Спроба повернути чужу книгу
        try {
            library.returnBook(1, 2);
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }

        // Успішне повернення книги
        library.returnBook(1, 1);
        System.out.println("Книгу №1 успішно повернуто");

        // Виведення доступних книг
        System.out.println("\nДоступні книги:");

        for (Book book : library.getAvailableBooks()) {
            System.out.println(book.getTitle());
        }
    }
}