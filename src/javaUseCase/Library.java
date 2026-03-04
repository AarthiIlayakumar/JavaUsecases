package javaUseCase;

public class Library 
{
	    private int bookId;
	    private String title;
	    private String author;
	    private boolean isAvailable;

	    public Library(int bookId, String title, String author) {
	        this.bookId = bookId;
	        this.title = title;
	        this.author = author;
	        this.isAvailable = true;
	    }

	    public void borrowBook() {
	        if (isAvailable) {
	            isAvailable = false;
	            System.out.println(title + " has been borrowed.");
	        } else {
	            System.out.println(title + " is not available.");
	        }
	    }

	    public void returnBook() {
	        isAvailable = true;
	        System.out.println(title + " has been returned.");
	    }

	    public void displayBookInfo() {
	        System.out.println("Book ID: " + bookId);
	        System.out.println("Title: " + title);
	        System.out.println("Author: " + author);
	        System.out.println("Available: " + isAvailable);
	    }
	    public static void main(String[] args) 
	    {
	    	
	        Library acc1 = new Library(101, "harry porter","astina");
	        
	        acc1.displayBookInfo();
	        acc1.borrowBook();
	        acc1.returnBook();
	        
	    }
	}


