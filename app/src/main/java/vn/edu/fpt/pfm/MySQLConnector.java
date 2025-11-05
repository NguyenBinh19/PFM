package vn.edu.fpt.pfm;

        import android.util.Log;

        import java.sql.Connection;
        import java.sql.DriverManager;
        import java.sql.PreparedStatement;
        import java.sql.ResultSet;
        import java.util.Objects;

public class MySQLConnector {

    private static final String URL = "jdbc:mysql://localhost:3306/";
    private static final String USER = "root";
    private static final String PASSWORD = "root";
    public static boolean login(String email, String password) {
        try {
            Class.forName("com.mysql.jdbc.Driver");
            Connection conn = DriverManager.getConnection(URL, USER, PASSWORD);

            String query = "SELECT * FROM users WHERE email=? AND password=?";
            PreparedStatement stmt = conn.prepareStatement(query);
            stmt.setString(1, email);
            stmt.setString(2, password);

            ResultSet rs = stmt.executeQuery();
            boolean success = rs.next();

            rs.close();
            stmt.close();
            conn.close();

            return success;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
    public static boolean register(String email, String password) {
        try {
            Class.forName("com.mysql.jdbc.Driver");
            Connection conn = DriverManager.getConnection(
                    "jdbc:mysql://10.0.2.2:3306/PFM", "root", "root"
            );

            // Kiểm tra email đã tồn tại chưa
            String checkQuery = "SELECT * FROM users WHERE email=?";
            PreparedStatement checkStmt = conn.prepareStatement(checkQuery);
            checkStmt.setString(1, email);
            ResultSet checkRs = checkStmt.executeQuery();

            if (checkRs.next()) {
                // Email đã tồn tại
                checkRs.close();
                checkStmt.close();
                conn.close();
                return false;
            }

            checkRs.close();
            checkStmt.close();

            // Thêm người dùng mới
            String insertQuery = "INSERT INTO users (email, password) VALUES (?, ?)";
            PreparedStatement insertStmt = conn.prepareStatement(insertQuery);
            insertStmt.setString(1, email);
            insertStmt.setString(2, password);

            int rowsInserted = insertStmt.executeUpdate();

            insertStmt.close();
            conn.close();

            return rowsInserted > 0;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

}