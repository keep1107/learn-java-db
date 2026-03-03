
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DB_Prestatement {

	public static void main(String[] args) throws SQLException {
		String url="jdbc:mysql://localhost:3307/test01";
		String user ="root";
		String password="root123";
		Connection conn=DriverManager.getConnection(url,user,password);
        try(conn){
        	update(conn);
        	select(conn);
        }
	}
	public static void update(Connection conn) throws SQLException{
		String sql="update person set phone=? where id=?;";
		var prestam=conn.prepareStatement(sql);
		try(prestam){
			prestam.setString(1,"0972365441");//第一是phone
			prestam.setInt(2, 1);//第二是id 
			prestam.executeUpdate();
		}
	}
	public static void select(Connection conn) throws SQLException{
		String sql="select * from person;";
		var prestam=conn.prepareStatement(sql);
		try(prestam){
			var result=prestam.executeQuery();
			while(result.next()) {
				var id=result.getInt("id");
				var name=result.getString("name");
				var age=result.getInt("age");
				var city=result.getString("city");
				var phone=result.getString("phone");
				System.out.println(id+"  "+name+"  "+age+"  "+city+"  "+phone);
			}
		}
	}

}
