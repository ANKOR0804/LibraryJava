public class Book {
    private final int id;
    private final String title;
    private final String author;
    private final String genre;
    private final int publicationYear;

    public Book(int id, String title, String author, String genre, int publicationYear) {
        if (id <= 0) {
            throw new IllegalArgumentException("Недійсний ідентифікатор книги");
        }

        if (title == null || title.isBlank()) {
            throw new IllegalArgumentException("Неприпустима назва книги");
        }

        if (author == null || author.isBlank()) {
            throw new IllegalArgumentException("Неприпустимий автор");
        }

        if (genre == null || genre.isBlank()) {
            throw new IllegalArgumentException("Неприпустима назва жанру");
        }

        if (publicationYear <= 0) {
            throw new IllegalArgumentException("Недійсний рік публікації");
        }

        this.id = id;
        this.title = title;
        this.author = author;
        this.genre = genre;
        this.publicationYear = publicationYear;
    }

    public int getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public String getGenre() {
        return genre;
    }

    public int getPublicationYear() {
        return publicationYear;
    }

    @Override
    public int hashCode() {
        return Integer.hashCode(id);
    }
}
