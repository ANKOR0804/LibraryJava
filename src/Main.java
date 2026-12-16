public class Main {
    public static void main(String[] args) {
        Library library = new Library();

        library.addBook(new Book(1, "1984", "George Orwell", "Dystopia", 1949));
        library.addBook(new Book(2, "Animal Farm", "George Orwell", "Satire", 1945));
        library.addBook(new Book(3, "The Hobbit", "J.R.R. Tolkien", "Fantasy", 1937));
        library.addBook(new Book(4, "Dune", "Frank Herbert", "Science Fiction", 1965));
        library.addBook(new Book(5, "The Shining", "Stephen King", "Horror", 1977));

        library.registerReader(new Reader(1, "Anton", "anton@gmail.com"));
        library.registerReader(new Reader(2, "Alex", "alex@gmail.com"));
        library.registerReader(new Reader(3, "Max", "max@gmail.com"));
        library.registerReader(new Reader(4, "John", "john@gmail.com"));
        library.registerReader(new Reader(5, "Andrew", "andrew@gmail.com"));

        System.out.println("=== Тест 1. Запис у чергу ===");

        library.borrowBook(1, 1);
        library.joinWaitingQueue(1, 2);
        library.joinWaitingQueue(1, 3);

        System.out.println("Читачі №2 та №3 додані до черги");

        System.out.println("\n=== Тест 2. Повторний запис ===");

        try {
            library.joinWaitingQueue(1, 2);
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }

        System.out.println("\n=== Тест 3. Черга на доступну книгу ===");

        try {
            library.joinWaitingQueue(2, 3);
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }

        System.out.println("\n=== Тест 4. Черга на власну книгу ===");

        try {
            library.joinWaitingQueue(1, 1);
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }

        System.out.println("\n=== Тест 5. Автоматична видача FIFO ===");

        library.returnBook(1, 1);
        library.returnBook(1, 2);
        System.out.println("Книга успішно передана від читача №1 до №2, а потім до №3");

        library.returnBook(1, 3);

        System.out.println("\n=== Тест 6. Пропуск читача з трьома книгами ===");

        library.borrowBook(1, 1);

        library.joinWaitingQueue(1, 2);
        library.joinWaitingQueue(1, 3);

        library.borrowBook(2, 2);
        library.borrowBook(3, 2);
        library.borrowBook(4, 2);

        library.returnBook(1, 1);
        library.returnBook(1, 3);

        System.out.println("Читача №2 пропущено. Книгу отримав читач №3");

        System.out.println("\n=== Тест 7. Видалення читача з черги ===");

        library.borrowBook(1, 1);

        library.joinWaitingQueue(1, 4);
        library.joinWaitingQueue(1, 5);

        library.removeReader(4);

        library.returnBook(1, 1);
        library.returnBook(1, 5);

        System.out.println("Читача №4 видалено. Книгу отримав читач №5");

        System.out.println("\n=== Тест 8. Повернення книги без черги ===");

        library.borrowBook(5, 1);
        library.returnBook(5, 1);

        System.out.println("Книгу успішно повернуто");

        System.out.println("\n=== Тест 9. Очищення порожньої черги ===");

        library.borrowBook(1, 1);
        library.joinWaitingQueue(1, 3);

        library.returnBook(1, 1);
        library.returnBook(1, 3);

        library.borrowBook(1, 1);
        library.joinWaitingQueue(1, 3);

        library.returnBook(1, 1);
        library.returnBook(1, 3);

        System.out.println("Повторне створення черги працює");

        System.out.println("\n=== Доступні книги ===");

        for (Book book : library.getAvailableBooks()) {
            System.out.println(book.getTitle());
        }

        System.out.println("\nТестування завершено");
    }
}