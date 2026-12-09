public class Reader {
    private final int id;
    private final String name;
    private final String email;

    public Reader(int id, String name, String email) {
        if (id <= 0) {
            throw new IllegalArgumentException("Недійсний ідентифікатор читача");
        }

        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Неприпустиме ім'я читача");
        }

        if (email == null || email.isBlank()) {
            throw new IllegalArgumentException("Неприпустима електронна адреса");
        }

        this.id = id;
        this.name = name;
        this.email = email;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }
}
