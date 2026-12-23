package Bird;

public class Book {
    protected String title;

    public Book(String title) {
        this.title = title;
    }

    @Override
    public String toString() {
        return "Ном: " + title;
    }
}
