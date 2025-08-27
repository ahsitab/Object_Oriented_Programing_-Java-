package lab1;

import java.util.Scanner;

public class Book {
	    private String title;
	    private String author;
	    private int pages;

	    public Book(String title, String author, int pages) {
	        this.title = title;
	        this.author = author;
	        this.pages = pages;
	    }

	    public String getTitle() {
	        return title;
	    }

	    public String getAuthor() {
	        return author;
	    }

	    public int getPages() {
	        return pages;
	    }

	    
	    public int compareTo(Book otherBook) {
	        if (this.pages > otherBook.pages) {
	            return 1;
	        } else if (this.pages < otherBook.pages) {
	            return -1;
	        }
	        return 0;
	    }
	}

	public class Main {
	    public static void displayAll(Book[] books) {
	        for (Book book : books) {
	            System.out.println("Title: " + book.getTitle());
	            System.out.println("Author: " + book.getAuthor());
	            System.out.println("Pages: " + book.getPages());
	            System.out.println("-----------------------");
	        }
	    }

	    public static boolean isHeavier(Book book) {
	        return book.getPages() > 500;
	    }

	    public static void main(String[] args) {
	        Scanner scanner = new Scanner(System.in);
	        Book[] books = new Book[5];

	        for (int i = 0; i < 5; i++) {
	            System.out.println("Enter details for Book " + (i + 1) + ":");
	            System.out.print("Title: ");
	            String title = scanner.nextLine();
	            System.out.print("Author: ");
	            String author = scanner.nextLine();
	            System.out.print("Pages: ");
	            int pages = Integer.parseInt(scanner.nextLine());

	            books[i] = new Book(title, author, pages);
	            System.out.println("-----------------------");
	        }

	        System.out.println("All Book details:");
	        displayAll(books);

	        for (int i = 0; i < 5; i++) {
	            System.out.println("Is Book " + (i + 1) + " heavier than 500 pages? " + isHeavier(books[i]));
	        }

	        System.out.println("Comparing Books based on pages:");
	        for (int i = 0; i < 4; i++) {
	            int comparisonResult = books[i].compareTo(books[i + 1]);
	            String comparison = comparisonResult > 0 ? "greater" : (comparisonResult < 0 ? "smaller" : "equal");
	            System.out.println("Book " + (i + 1) + " has " + comparison + " pages than Book " + (i + 2));
	        }
	    }
	}