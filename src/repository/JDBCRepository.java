package repository;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.Types;
import java.util.ArrayList;
import java.util.List;

import com.library.dto.Author;
import com.library.dto.Book;

public class JDBCRepository {

	// Author operations
	public void insertAuthor(Author author) {
		String sql = "Insert INTO authors(author_name, author_address) VALUES (?,?)";
		try (Connection con = DBConnection.getConnection();
				PreparedStatement ps = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
			ps.setString(1, author.getAuthorName());
			ps.setString(2, author.getAuthorAddress());
			ps.executeUpdate();
			try (ResultSet keys = ps.getGeneratedKeys()) {
				if (keys.next())
					author.setAuthorId(keys.getInt(1));
			}

		} catch (SQLException e) {
			e.printStackTrace();
		}

	}

	public void updateAuthor(Author author) {
		String sql = "UPDATE Authors set author_name=?, author_address=? WHERE author_id=?";
		try (Connection con = DBConnection.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {
			ps.setString(1, author.getAuthorName());
			ps.setString(2, author.getAuthorAddress());
			ps.setInt(3, author.getAuthorId());
			ps.executeUpdate();
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

	public boolean deleteAuthor(int authorId) {
		String sql = "DELETE FROM Authors WHERE author_id=?";
		try (Connection con = DBConnection.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {
			ps.setInt(1, authorId);
			int rows = ps.executeUpdate();
			return rows > 0;
		} catch (SQLException e) {
			e.printStackTrace();
			return false;
		}
	}

	public Author findAuthorById(int authorId) {
		String sql = "SELECT * FROM Authors WHERE author_id=?";
		try (Connection con = DBConnection.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {
			ps.setInt(1, authorId);
			try (ResultSet rs = ps.executeQuery()) {
				if (rs.next()) {
					return new Author(rs.getInt("author_id"), rs.getString("author_name"),
							rs.getString("author_address"));
				}
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return null;

	}

	public List<Author> getAllAuthors() {
		List<Author> list = new ArrayList<Author>();
		String sql = "SELECT  * FROM Authors";
		try (Connection con = DBConnection.getConnection();
				Statement stmt = con.createStatement();
				ResultSet rs = stmt.executeQuery(sql)) {
			while (rs.next()) {
				list.add(new Author(rs.getInt("author_id"), rs.getString("author_name"),
						rs.getString("author_address")));
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return list;

	}

	public void insertBook(Book book) {
		String sql = "INSERT INTO Books (book_name, book_price, author_id) VALUES (?, ?, ?)";
		try (Connection con = DBConnection.getConnection();
				PreparedStatement ps = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

			
			ps.setString(1, book.getBookName());

			
			if (book.getBookPrice() != null) {
				ps.setInt(2, book.getBookPrice());
			} else {
				ps.setNull(2, Types.INTEGER);
			}

			
			if (book.getAuthorId() > 0) {
				ps.setInt(3, book.getAuthorId());
			} else {
				ps.setNull(3, Types.INTEGER);
			}

			ps.executeUpdate();

			try (ResultSet keys = ps.getGeneratedKeys()) {
				if (keys.next()) {
					book.setBookId(keys.getInt(1));
				}
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

	public void updateBook(Book book) {
		String sql = "UPDATE Books SET book_name=?, book_price=?, author_id=? WHERE book_id=?";
		try (Connection con = DBConnection.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {
			ps.setString(1, book.getBookName());

			if (book.getBookPrice() != null) {
				ps.setInt(2, book.getBookPrice());
			} else {
				ps.setNull(2, Types.INTEGER);
			}
			if (book.getAuthorId() > 0) {
				ps.setInt(3, book.getAuthorId());
			} else {
				ps.setNull(3, Types.INTEGER);
			}
			ps.setInt(4, book.getBookId());

			ps.executeUpdate();

		} catch (SQLException e) {
			e.printStackTrace();
		}

	}

	public boolean deleteBook(int bookId) {
		String sql = "DELETE FROM Books WHERE book_id=?";
		try (Connection con = DBConnection.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {
			ps.setInt(1, bookId);
			int rows = ps.executeUpdate();
			return rows > 0;
		} catch (SQLException e) {
			e.printStackTrace();
			return false;
		}
	}

	public Book findBookById(int bookId) {
		String sql = "SELECT * FROM Books WHERE book_id=?";
		try (Connection con = DBConnection.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {
			ps.setInt(1, bookId);
			try (ResultSet rs = ps.executeQuery()) {
				if (rs.next()) {
					int id = rs.getInt("book_id");
					String name = rs.getString("book_name");
					// price may be null
					int priceVal = rs.getInt("book_price");
					Integer price = rs.wasNull() ? null : priceVal;

					// author_id may be null in DB -> using getInt then wasNull / or getObject
					int authorId = rs.getInt("author_id"); // 0 if null
					if (rs.wasNull())
						authorId = 0; // keep 0 as "unknown"

//					int price = rs.getInt("book_price"); // may be null
					return new Book(id, name, authorId, price);
				}
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return null;
	}

	public List<Book> getAllBooks() {
		List<Book> list = new ArrayList<>();
		String sql = "SELECT * FROM Books";
		try (Connection con = DBConnection.getConnection();
				Statement stmt = con.createStatement();
				ResultSet rs = stmt.executeQuery(sql)) {
			while (rs.next()) {
				int id = rs.getInt("book_id");
				String name = rs.getString("book_name");
				int priceVal = rs.getInt("book_price");
				Integer price = rs.wasNull() ? null : priceVal;
				int authorId = rs.getInt("author_id");
				if (rs.wasNull())
					authorId = 0;
//				int price = rs.getInt("book_price");
				list.add(new Book(id, name, price, authorId));
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return list;
	}

}
