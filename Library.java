package com.tka.june16;

import java.util.ArrayList;

public class Library {
	

	

	
	    private ArrayList<Book> books = new ArrayList<>();
	    private ArrayList<Member> members = new ArrayList<>();

	    public void addBook(Book b) { books.add(b); }
	    public void registerMember(Member m) { members.add(m); }

	    public void viewBooks() {
	        for (Book b : books) b.displayBook();
	    }

	    public void searchBookByTitle(String title) {
	        for (Book b : books) {
	            if (b.getTitle().equalsIgnoreCase(title)) b.displayBook();
	        }
	    }

	    public void issueBook(int bookId, int memberId) {
	        Book book = null;
	        Member member = null;

	        for (Book b : books) if (b.getBookId() == bookId) book = b;
	        for (Member m : members) if (m.getMemberId() == memberId) member = m;

	        if (book == null || member == null) {
	            System.out.println("Invalid book/member ID!");
	            return;
	        }

	        if (!book.isAvailable()) {
	            System.out.println("Book already issued!");
	            return;
	        }

	        book.issueBook();
	        System.out.println("Book issued to " + member.getName());
	    }

	    public void returnBook(int bookId) {
	        for (Book b : books) {
	            if (b.getBookId() == bookId) {
	                b.returnBook();
	                System.out.println("Book returned successfully!");
	                return;
	            }
	        }
	        System.out.println("Book not found!");
	    }
	}

