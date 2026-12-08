import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class RevisionJDBC {
public static void main(String[] args) {
	String dpath="com.mysql.cj.jdbc.Driver";
	String url="jdbc:mysql://localhost:3306/student";
	String user="root";
	String password="Nagesh@1379";
	String query="Select * from students";
	Connection con=null;
	Statement stmt=null;
	ResultSet rs=null;
	try {
		//Load the driver
		Class.forName(dpath);
		
		//establish connection
		  con=DriverManager.getConnection(url,user,password);
		 
		 //create a medium
		  stmt=con.createStatement();
		 
		 //send the query and get the query
		  rs=stmt.executeQuery(query);
		 
		 while(rs.next()) {
			 System.out.println(rs.getInt("id")+" "+rs.getString("name"));
		 }
		 
		
	}
	catch(Exception e) {
		e.printStackTrace();
	}
	
	finally {
		try {
			con.close();
			stmt.close();
			rs.close();
		}
		catch(Exception e) {
			e.printStackTrace();
		}
	}
	
}
}
