package Bird;

public class BookMain {
	
	    public static void main(String[] args) {
	        Book[] books = new Book[3];
	        books[0] = new Book("Тунгалаг Тамир");
	        books[1] = new EBook("Java", 5);
	        books[2] = new AudioBook("Үлгэр", 95);

	        for (int i = 0; i < books.length; i++) {
	            System.out.println(books[i]);
	        }
	    }
}
