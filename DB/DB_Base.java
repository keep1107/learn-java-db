
public class DB_Base {

	public static void main(String[] args) {//老師未教的MySQL連線
		String url = "jdbc:mysql://localhost:3307/MySQL80";
        String user ="root";
        String password="OOOOO";
        try(Connection conn=DriverManager.getConnection(url,user,password)){
        	System.out.println("成功連線！！");
        }catch(Exception e) {
        	System.out.println("失敗連線……");
        	e.printStackTrace();
        }
	}

}
