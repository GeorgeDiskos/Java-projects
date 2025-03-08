package classes;

public class Book {
	
	 private String Title;
	 private String Author;
	 private String Genre;
	 private int numOfPages;
	
	
	public Book(String title, String author, String genre, int numOfPages) {
		super();
		Title = title;
		Author = author;
		Genre = genre;
		this.numOfPages = numOfPages;
	}


	public String getTitle() {
		return Title;
	}


	public void setTitle(String title) {
		Title = title;
	}


	public String getAuthor() {
		return Author;
	}


	public void setAuthor(String author) {
		Author = author;
	}


	public String getGenre() {
		return Genre;
	}


	public void setGenre(String genre) {
		Genre = genre;
	}


	public int getNumOfPages() {
		return numOfPages;
	}


	public void setNumOfPages(int numOfPages) {
		this.numOfPages = numOfPages;
	}


	@Override
	public String toString() {
		return "Book [Title=" + Title + ", Author=" + Author + ", Genre=" + Genre + ", numOfPages=" + numOfPages + "]";
	}
	
	
	
	
}
