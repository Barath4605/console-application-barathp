package Service;

import Model.User;

import java.sql.*;
import java.util.HashMap;

public class DatabaseHelper {

    private static final String URL = "jdbc:sqlite:bank.db";

    public static Connection connect() throws SQLException {
        return DriverManager.getConnection(URL);
    }

    public static void createTable() {
        String sql = """
                CREATE TABLE IF NOT EXISTS users (
                    username TEXT,
                    accountNumber TEXT PRIMARY KEY UNIQUE,
                    email TEXT UNIQUE,
                    password TEXT,
                    phoneNumber TEXT UNIQUE,
                    pin TEXT,
                    balance REAL DEFAULT 0
                );
                """;
        try (Connection conn = connect(); Statement stmt = conn.createStatement()) {
            stmt.execute(sql);
        } catch (SQLException e) {
            System.out.println("Error creating table: " + e.getMessage());
        }
    }

    public static void saveUser(User user) {
        String sql = "INSERT INTO users VALUES (?,?,?,?,?,?,?)";
        try (Connection conn = connect(); PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, user.getUsername());
            pstmt.setString(2, user.getAccountNumber());
            pstmt.setString(3, user.getEmail());
            pstmt.setString(4, user.getPassword());
            pstmt.setString(5, user.getPhoneNumber());
            pstmt.setString(6, user.getPin());
            pstmt.setDouble(7, user.getBalance());
            pstmt.executeUpdate();
        } catch (SQLException e) {
            System.out.println("Error saving user: " + e.getMessage());
        }
    }

    public static HashMap<String, User> loadUsers() {
        HashMap<String, User> users = new HashMap<>();
        String sql = "SELECT * FROM users";
        try (Connection conn = connect(); Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                User user = new User();
                user.setUsername(rs.getString("username"));
                user.setAccountNumber(rs.getString("accountNumber"));
                user.setEmail(rs.getString("email"));
                user.setPassword(rs.getString("password"));
                user.setPhoneNumber(rs.getString("phoneNumber"));
                user.setPin(rs.getString("pin"));
                user.deposit(rs.getDouble("balance"));
                users.put(user.getAccountNumber(), user);
            }
        } catch (SQLException e) {
            System.out.println("Error loading users: " + e.getMessage());
        }
        return users;
    }

    public static void updateBalance(User user) {
        String sql = "UPDATE users SET balance =  ? WHERE accountNumber = ?";

        try(Connection connection = connect(); PreparedStatement pstm = connection.prepareStatement(sql)) {
            pstm.setDouble(1, user.getBalance());
            pstm.setString(2, user.getAccountNumber());
            pstm.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}