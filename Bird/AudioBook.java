package Bird;

public class AudioBook extends Book {
    private int minutes;

    public AudioBook(String title, int minutes) {
        super(title);
        this.minutes = minutes;
    }

    @Override
    public String toString() {
        return "Аудио: " + title + " (" + minutes + " мин)";
    }
}