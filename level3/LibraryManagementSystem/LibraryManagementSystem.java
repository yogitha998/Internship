package package1;

import java.sql.*;
import java.util.Scanner;

public class LibraryManagementSystem {
    static final String URL = "jdbc:mysql://localhost:3306/library_db";
    static final String USER = "root"; // your MySQL username
    static final String PASS = "1234"; // your MySQL password

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try (Connection conn = DriverManager.getConnection(URL, USER, PASS)) {
            while (true) {
                System.out.println("\n--- Library Management ---");
                System.out.println("1. Add Book");
                System.out.println("2. View Books");
                System.out.println("3. Borrow Book");
                System.out.println("4. Return Book");
                System.out.println("5. Exit");
                System.out.print("Choose option: ");
                int choice = sc.nextInt();
                sc.nextLine();

                switch (choice) {
                    case 1:
                        System.out.print("Enter book title: ");
                        String title = sc.nextLine();
                        System.out.print("Enter author: ");
                        String author = sc.nextLine();
                        addBook(conn, title, author);
                        break;
                    case 2:
                        viewBooks(conn);
                        break;
                    case 3:
                        System.out.print("Enter user id: ");
                        int userId = sc.nextInt();
                        System.out.print("Enter book id: ");
                        int bookId = sc.nextInt();
                        borrowBook(conn, userId, bookId);
                        break;
                    case 4:
                        System.out.print("Enter user id: ");
                        int uid = sc.nextInt();
                        System.out.print("Enter book id: ");
                        int bid = sc.nextInt();
                        returnBook(conn, uid, bid);
                        break;
                    case 5:
                        System.out.println("Exiting...");
                        return;
                    default:
                        System.out.println("Invalid option.");
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    static void addBook(Connection conn, String title, String author) throws SQLException {
        String sql = "INSERT INTO books(title, author, available) VALUES (?, ?, true)";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, title);
            ps.setString(2, author);
            ps.executeUpdate();
            System.out.println("Book added.");
        }
    }

    static void viewBooks(Connection conn) throws SQLException {
        String sql = "SELECT * FROM books";
        try (Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                System.out.println(rs.getInt("id") + " - " + rs.getString("title") +
                        " by " + rs.getString("author") +
                        " | Available: " + rs.getBoolean("available"));
            }
        }
    }

    static void borrowBook(Connection conn, int userId, int bookId) throws SQLException {
        String checkSql = "SELECT available FROM books WHERE id=?";
        try (PreparedStatement ps = conn.prepareStatement(checkSql)) {
            ps.setInt(1, bookId);
            ResultSet rs = ps.executeQuery();
            if (rs.next() && rs.getBoolean("available")) {
                String update = "UPDATE books SET available=false WHERE id=?";
                try (PreparedStatement ps2 = conn.prepareStatement(update)) {
                    ps2.setInt(1, bookId);
                    ps2.executeUpdate();
                }
                logTransaction(conn, userId, bookId, "BORROW");
                System.out.println("Book borrowed.");
            } else {
                System.out.println("Book not available.");
            }
        }
    }

    static void returnBook(Connection conn, int userId, int bookId) throws SQLException {
        String update = "UPDATE books SET available=true WHERE id=?";
        try (PreparedStatement ps = conn.prepareStatement(update)) {
            ps.setInt(1, bookId);
            ps.executeUpdate();
        }
        logTransaction(conn, userId, bookId, "RETURN");
        System.out.println("Book returned.");
    }

    static void logTransaction(Connection conn, int userId, int bookId, String action) throws SQLException {
        String sql = "INSERT INTO transactions(book_id, user_id, action) VALUES (?, ?, ?)";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, bookId);
            ps.setInt(2, userId);
            ps.setString(3, action);
            ps.executeUpdate();
        }
    }
}