package classes;

import java.util.ArrayList;

public class Library {
		
	private ArrayList<Book> lib1;

	public Library() {
		lib1 = new ArrayList<>();
	}
	
	public void AddBook(Book book) {
		lib1.add(book);
	}
	
	public void removeBook(Book book) {
		lib1.remove(book);
	}
	
	public void DisplayBooks() {
		for(Book book : lib1) {
			System.out.println(book);
		}
	}
	
	 public ArrayList<Book> getBooks() {
	        return lib1;
	    }
}
