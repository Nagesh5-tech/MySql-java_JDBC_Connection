
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

public class DeleteOperationJDBC {
public static void main(String[] args) {
	Scanner sc=new Scanner(System.in);
	Connection con=null;
	PreparedStatement ps=null;
	int rs=0;
	String dpath="com.mysql.cj.jdbc.Driver";
	String user="root";
	String password="Nagesh@1379";
	String url="jdbc:mysql://localhost:3306/sqlcourse";
	String SQL="delete from student where rollnumber=? and password=?";
	
	try {
		Class.forName(dpath);
		con=DriverManager.getConnection(url,user,password);
		ps=con.prepareStatement(SQL);
		System.out.println("Enter roll number:");
		String rollnumber=sc.next();
		System.out.println("Enter password:");
		String pwd=sc.next();
		ps.setString(1,rollnumber);
		ps.setString(2, pwd);
		rs=ps.executeUpdate();
		
		System.out.println(rs+" row deleted..............");
		/*if(rs.next()) {
			System.out.println(rs.getInt(1)+" "+rs.getString(2)+" "+rs.getInt(3));
		}else {
			InvalidCredentialException ice=new InvalidCredentialException();
			System.out.println(ice.getMessage());
		}*/
		
		}
	catch(Exception e) {
		e.printStackTrace();
	}
	finally {
		
			try {
				if(con!=null) con.close();
				if(ps!=null) ps.close();
				
				if(sc!=null) sc.close();
				
			} catch (Exception e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		
	}
}
}

