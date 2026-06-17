package com.tka.june16;

public class Book {
	
	private int bookId;
    private String title;
    private String author;
    private int year;
    private boolean isAvailable;

    public Book(int bookId, String title, String author, int year) {
        this.bookId = bookId;
        this.title = title;
        this.author = author;
        this.year = year;
        this.isAvailable = true; // default available
    }

    public int getBookId() { return bookId; }
    public String getTitle() { return title; }
    public String getAuthor() { return author; }
    public boolean isAvailable() { return isAvailable; }

    public void issueBook() { isAvailable = false; }
    public void returnBook() { isAvailable = true; }

    public void displayBook() {
        System.out.println(bookId + " | " + title + " | " + author + " | " + year + " | " + (isAvailable ? "Available" : "Issued"));
    }
}


