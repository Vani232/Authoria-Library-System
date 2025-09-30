//package Service;
//
//import java.util.List;
//import java.util.Scanner;
//
//import com.library.dto.Author;
//import com.library.dto.Book;
//
//import repository.JDBCRepository;
//
//public class BookService {
//
//	private final JDBCRepository repo;
//	private final Scanner sc;
//
//	public BookService(JDBCRepository repo, Scanner sc) {
//		super();
//		this.repo = repo;
//		this.sc = sc;
//	}
//
//	// add Author
//	public void addAuthor() {
//		System.out.println("Enter the author name: ");
//		String name = sc.nextLine().trim();
//		System.out.println("Enter the author address: ");
//		String address = sc.nextLine().trim();
//		Author a = new Author(0, name, address);
//		repo.insertAuthor(a);
//		System.out.println("Author added with id : " + a.getAuthorId());
//
//	}
//
//	// remove Author
//	public void removeAuthor() {
//		System.out.println("Enter the Author Id to remove: ");
//		int id = Integer.parseInt(sc.nextLine());
//		boolean ok = repo.deleteAuthor(id);
//		System.out.println(ok ? "Author removed. " : "Author not found or removal failed.");
//	}
//
//	// update Author
//	public void updateAuthor() {
//		System.out.println("Enter the Author Id to update: ");
//		int id = Integer.parseInt(sc.nextLine());
//		Author existing = repo.findAuthorById(id);
//		if (existing == null) {
//			System.out.println("Author not found.");
//			return;
//		}
//		System.out.print("New name (blank to keep '" + existing.getAuthorName() + "'): ");
//		String name = sc.nextLine().trim();
//		System.out.print("New address (blank to keep '" + existing.getAuthorAddress() + "'): ");
//		String address = sc.nextLine().trim();
//		if (!name.isEmpty())
//			existing.setAuthorName(name);
//		if (!address.isEmpty())
//			existing.setAuthorAddress(address);
//		repo.updateAuthor(existing);
//		System.out.println("Author updated.");
//	}
//
//	// 4. Add Book (now with optional price)
//	public void addBook() {
//		System.out.print("Enter book name: ");
//		String bookName = sc.nextLine().trim();
//
//		List<Author> authors = repo.getAllAuthors();
//		if (authors.isEmpty()) {
//			System.out.println("No authors found. Add an author first.");
//			return;
//		}
//
//		System.out.println("Select author id from list below:");
//		authors.forEach(a -> System.out.println(a.getAuthorId() + " - " + a.getAuthorName()));
//		System.out.print("Author id (enter 0 for none): ");
//		int authorId;
//		try {
//			authorId = Integer.parseInt(sc.nextLine().trim());
//		} catch (NumberFormatException e) {
//			System.out.println("Invalid author id. Using 0.");
//			authorId = 0;
//		}
//
//		// Price: optional integer (can be null)
//		System.out.print("Enter book price (optional, press Enter to skip): ");
//		String priceInput = sc.nextLine().trim();
//		Integer price = null;
//		if (!priceInput.isEmpty()) {
//			try {
//				price = Integer.valueOf(priceInput);
//				if (price < 0) {
//					System.out.println("Negative price not allowed. Using null.");
//					price = null;
//				}
//			} catch (NumberFormatException e) {
//				System.out.println("Invalid price format. Price will be left empty.");
//				price = null;
//			}
//		}
//
//		Book b = new Book(0, bookName, price, authorId); // ensure DTO constructor accepts price
//		repo.insertBook(b);
//		System.out.println("Book added with id: " + b.getBookId());
//	}
//
//	// 5. Update Book (now supports updating price)
//	public void updateBook() {
//		System.out.print("Enter book id to update: ");
//		int id;
//		try {
//			id = Integer.parseInt(sc.nextLine().trim());
//		} catch (NumberFormatException e) {
//			System.out.println("Invalid id.");
//			return;
//		}
//
//		Book b = repo.findBookById(id);
//		if (b == null) {
//			System.out.println("Book not found.");
//			return;
//		}
//
//		System.out.print("New book name (blank keep '" + b.getBookName() + "'): ");
//		String newName = sc.nextLine().trim();
//		if (!newName.isEmpty())
//			b.setBookName(newName);
//
//		System.out.print("New author id (0 keep " + b.getAuthorId() + "): ");
//		String aid = sc.nextLine().trim();
//		if (!aid.isEmpty()) {
//			try {
//				int newAid = Integer.parseInt(aid);
//				if (newAid != 0)
//					b.setAuthorId(newAid);
//			} catch (NumberFormatException e) {
//				System.out.println("Invalid author id input. Keeping old value.");
//			}
//		}
//		// Update price
//		System.out.print("New price (blank to keep " + (b.getBookPrice() == null ? "null" : b.getBookPrice())
//				+ ", enter 'null' to clear): ");
//		String p = sc.nextLine().trim();
//		if (!p.isEmpty()) {
//			if (p.equalsIgnoreCase("null")) {
//				b.setBookPrice(null); // clear price
//			} else {
//				try {
//					Integer newPrice = Integer.valueOf(p);
//					if (newPrice >= 0)
//						b.setBookPrice(newPrice);
//					else
//						System.out.println("Negative price ignored, keeping old price.");
//				} catch (NumberFormatException e) {
//					System.out.println("Invalid price format, keeping old price.");
//				}
//			}
//		}
//
//		repo.updateBook(b);
//		System.out.println("Book updated.");
//	}
//
//	// list all authors and books
//	public void listAll() {
//		System.out.println("Authors:");
//		repo.getAllAuthors().forEach(System.out::println);
//		System.out.println("\nBooks:");
//		repo.getAllBooks().forEach(book -> {
//			String authorName = "Unknown";
//			Author a = repo.findAuthorById(book.getAuthorId());
//			if (a != null)
//				authorName = a.getAuthorName();
//			System.out.println(book + " AuthorName=" + authorName);
//		});
//	}
//
//}
package Service;

import java.util.List;
import java.util.Scanner;

import com.Besent.LibraryManagement.serviceInterFace.BookserviceInterface;
import com.library.dto.Author;
import com.library.dto.Book;

import repository.JDBCRepository;

public class BookService implements BookserviceInterface {

	private final JDBCRepository repo;
	private final Scanner sc;

	public BookService(JDBCRepository repo, Scanner sc) {
//        super();
		this.repo = repo;
		this.sc = sc;
	}

	@Override
	public void addAuthor() {
		System.out.println("Enter the author name: ");
		String name = sc.nextLine().trim();
		System.out.println("Enter the author address: ");
		String address = sc.nextLine().trim();
		Author a = new Author(0, name, address);
		repo.insertAuthor(a);
		System.out.println("Author added with id : " + a.getAuthorId());
	}

	@Override
	public void removeAuthor() {
		System.out.println("Enter the Author Id to remove: ");
		int id = Integer.parseInt(sc.nextLine());
		boolean ok = repo.deleteAuthor(id);
		System.out.println(ok ? "Author removed. " : "Author not found or removal failed.");
	}

	@Override
	public void updateAuthor() {
		System.out.println("Enter the Author Id to update: ");
		int id = Integer.parseInt(sc.nextLine());
		Author existing = repo.findAuthorById(id);
		if (existing == null) {
			System.out.println("Author not found.");
			return;
		}
		System.out.print("New name (blank to keep '" + existing.getAuthorName() + "'): ");
		String name = sc.nextLine().trim();
		System.out.print("New address (blank to keep '" + existing.getAuthorAddress() + "'): ");
		String address = sc.nextLine().trim();
		if (!name.isEmpty())
			existing.setAuthorName(name);
		if (!address.isEmpty())
			existing.setAuthorAddress(address);
		repo.updateAuthor(existing);
		System.out.println("Author updated.");

	}

	@Override
	public void addBook() {
		System.out.print("Enter book name: ");
		String bookName = sc.nextLine().trim();

		List<Author> authors = repo.getAllAuthors();
		if (authors.isEmpty()) {
			System.out.println("No authors found. Add an author first.");
			return;
		}

		System.out.println("Select author id from list below:");
		authors.forEach(a -> System.out.println(a.getAuthorId() + " - " + a.getAuthorName()));
		System.out.print("Author id (enter 0 for none): ");
		int authorId;
		try {
			authorId = Integer.parseInt(sc.nextLine().trim());
		} catch (NumberFormatException e) {
			System.out.println("Invalid author id. Using 0.");
			authorId = 0;
		}

		// Price: optional integer (can be null)
		System.out.print("Enter book price (optional, press Enter to skip): ");
		String priceInput = sc.nextLine().trim();
		Integer price = null;
		if (!priceInput.isEmpty()) {
			try {
				price = Integer.valueOf(priceInput);
				if (price < 0) {
					System.out.println("Negative price not allowed. Using null.");
					price = null;
				}
			} catch (NumberFormatException e) {
				System.out.println("Invalid price format. Price will be left empty.");
				price = null;
			}
		}

		Book b = new Book(0, bookName, price, authorId); // ensure DTO constructor accepts price
		repo.insertBook(b);
		System.out.println("Book added with id: " + b.getBookId());
	}

	@Override
	public void updateBook() {
		System.out.print("Enter book id to update: ");
		int id;
		try {
			id = Integer.parseInt(sc.nextLine().trim());
		} catch (NumberFormatException e) {
			System.out.println("Invalid id.");
			return;
		}

		Book b = repo.findBookById(id);
		if (b == null) {
			System.out.println("Book not found.");
			return;
		}

		System.out.print("New book name (blank keep '" + b.getBookName() + "'): ");
		String newName = sc.nextLine().trim();
		if (!newName.isEmpty())
			b.setBookName(newName);

		System.out.print("New author id (0 keep " + b.getAuthorId() + "): ");
		String aid = sc.nextLine().trim();
		if (!aid.isEmpty()) {
			try {
				int newAid = Integer.parseInt(aid);
				if (newAid != 0)
					b.setAuthorId(newAid);
			} catch (NumberFormatException e) {
				System.out.println("Invalid author id input. Keeping old value.");
			}
		}
		// Update price
		System.out.print("New price (blank to keep " + (b.getBookPrice() == null ? "null" : b.getBookPrice())
				+ ", enter 'null' to clear): ");
		String p = sc.nextLine().trim();
		if (!p.isEmpty()) {
			if (p.equalsIgnoreCase("null")) {
				b.setBookPrice(null); // clear price
			} else {
				try {
					Integer newPrice = Integer.valueOf(p);
					if (newPrice >= 0)
						b.setBookPrice(newPrice);
					else
						System.out.println("Negative price ignored, keeping old price.");
				} catch (NumberFormatException e) {
					System.out.println("Invalid price format, keeping old price.");
				}
			}
		}

		repo.updateBook(b);
		System.out.println("Book updated.");
	}

	@Override
	public void removeBook() {
		System.out.println("Enter the Book Id to remove: ");
		int id;
		try {
			id = Integer.parseInt(sc.nextLine().trim());
		} catch (NumberFormatException e) {
			System.out.println("Invalid id.");
			return;
		}
		boolean ok = repo.deleteBook(id);
		System.out.println(ok ? "Book removed." : "Book not found or removal failed.");
	}

	@Override
	public void listAll() {
		System.out.println("Authors:");
		repo.getAllAuthors().forEach(System.out::println);
		System.out.println("\nBooks:");
		repo.getAllBooks().forEach(book -> {
			String authorName = "Unknown";
			Author a = repo.findAuthorById(book.getAuthorId());
			if (a != null)
				authorName = a.getAuthorName();
			System.out.println(book + " AuthorName=" + authorName);
		});
	}

}
