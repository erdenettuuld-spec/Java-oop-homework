package Bird;

public class EBook extends Book {
    private double sizeMB;

    public EBook(String title, double sizeMB) {
        super(title);
        this.sizeMB = sizeMB;
    }

    @Override
    public String toString() {
        return "Цахим: " + title + " (" + (int) sizeMB + " MB)";
    }
}
