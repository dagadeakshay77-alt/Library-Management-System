package com.tka.june16;

import java.util.Scanner;

public class Main {
	
	public static void main(String[]args) {

	      Library lib = new Library();
		        try (Scanner sc = new Scanner(System.in)) {
					while (true) {
					    System.out.println("\n--- Library Menu ---");
					    System.out.println("1. Add Book");
					    System.out.println("2. View Books");
					    System.out.println("3. Register Member");
					    System.out.println("4. Issue Book");
					    System.out.println("5. Return Book");
					    System.out.println("6. Search Book");
					    System.out.println("7. Exit");
					    System.out.print("Enter choice: ");
					    int choice = sc.nextInt();

					    switch (choice) {
					        case 1:
					            System.out.print("Enter Book ID, Title, Author, Year: ");
					            int id = sc.nextInt(); sc.nextLine();
					            String title = sc.nextLine();
					            String author = sc.nextLine();
					            int year = sc.nextInt();
					            lib.addBook(new Book(id, title, author, year));
					            break;

					        case 2:
					            lib.viewBooks();
					            break;

					        case 3:
					            System.out.print("Enter Member ID, Name, Phone, Type(Student/Teacher): ");
					            int mid = sc.nextInt(); sc.nextLine();
					            String name = sc.nextLine();
					            String phone = sc.nextLine();
					            String type = sc.nextLine();
					            if (type.equalsIgnoreCase("Student"))
					                lib.registerMember(new StudentMember(mid, name, phone));
					            else
					                lib.registerMember(new TeacherMember(mid, name, phone));
					            break;

					        case 4:
					            System.out.print("Enter Book ID and Member ID: ");
					            lib.issueBook(sc.nextInt(), sc.nextInt());
					            break;

					        case 5:
					            System.out.print("Enter Book ID: ");
					            lib.returnBook(sc.nextInt());
					            break;

					        case 6:
					            System.out.print("Enter Book Title: ");
					            sc.nextLine();
					            lib.searchBookByTitle(sc.nextLine());
					            break;

					        case 7:
					            System.out.println("Exiting...");
					            return;
					            
					    }
					}
				}
		    }
		}

