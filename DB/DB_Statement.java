
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DB_Statement {//未放IDE  用cmd執行

	public static void main(String[] args) throws SQLException {
		String url = "jdbc:mysql://localhost:3307/test01";
        String user ="root";
        String password="○○○○○";
        Connection conn=DriverManager.getConnection(url,user,password);
        try(conn){
        	insert(conn);
        	select(conn);
        }

	}
	public static void insert(Connection conn) throws SQLException {
		var statm=conn.createStatement();
		String sql="insert into person (id,name,age,city,phone) values(3,'Alice',25,'Ncy','0912416511');";
		statm.execute(sql);
	}
	public static void select(Connection conn) throws SQLException  {
		var statm=conn.createStatement();
		String sql="select * from person;";
		var result=statm.executeQuery(sql);
		while(result.next()) {
			var id =result.getInt("id");
			var name=result.getString("name");
			var age=result.getInt("age");
			var city=result.getString("city");
			var phone=result.getString("phone");
			System.out.println(id+"  "+name+"  "+age+"  "+city+"  "+phone);
		}
	}

}
