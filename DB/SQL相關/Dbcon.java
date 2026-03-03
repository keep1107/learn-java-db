import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Dbcon {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3307/test01";
        String user = "root";
        String pass = "root123";

        try (Connection conn = DriverManager.getConnection(url, user, pass)) {
            System.out.println("✅ 連線成功: " + conn.getMetaData().getURL());
        } catch (SQLException e) {
               System.out.println("失敗");
                    }
    }
}