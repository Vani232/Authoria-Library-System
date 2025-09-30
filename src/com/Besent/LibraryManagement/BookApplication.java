package com.Besent.LibraryManagement;

import java.util.Scanner;

import Service.BookService;
import repository.JDBCRepository;

public class BookApplication {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		JDBCRepository repo = new JDBCRepository();
		BookService service = new BookService(repo, sc);

		while (true) {
			System.out.println(" Library Menu");
			System.out.println("1. Add Author");
			System.out.println("2. Remove Author");
			System.out.println("3. Update Author");
			System.out.println("4. Add Book");
			System.out.println("5. Update Book");
			System.out.println("6. Remove Book");
			System.out.println("7. List All");
			System.out.println("8. Exit");
			System.out.println("Enter choice: ");
			String line = sc.nextLine().trim();
			int choice = 0;
			try {
				choice = Integer.parseInt(line);
			} catch (NumberFormatException e) {
				System.out.println("Invalid input: please enter a number between 1 and 8.");
				continue;
			}

			if (choice < 1 || choice > 8) {
				System.out.println("Please enter a valid choice (1 - 8).");
				continue;
			}
			switch (choice) {
			case 1:
				service.addAuthor();
				break;
			case 2:
				service.removeAuthor();
				break;
			case 3:
				service.updateAuthor();
				break;
			case 4:
				service.addBook();
				break;
			case 5:
				service.updateBook();
				break;
			case 6:
				service.removeBook();
				break;
			case 7:
				service.listAll();
				break;
			case 8:
				System.out.println("Exiting...");
				sc.close();
				System.exit(0);
			default:
				System.out.println("Invalid choice");
			}

		}

	}

}
