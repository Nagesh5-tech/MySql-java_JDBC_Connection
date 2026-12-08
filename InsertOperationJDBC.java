import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Scanner;

public class InsertOperationJDBC {
public static void main(String[] args) {
	Scanner sc=new Scanner(System.in);
	Connection con=null;
	PreparedStatement ps=null;
	int rs=0;
	String dpath="com.mysql.cj.jdbc.Driver";
	String user="root";
	String password="Nagesh@1379";
	String url="jdbc:mysql://localhost:3306/student_records";
	String SQL="INSERT INTO student_records VALUES (?,?,?,?,?)";
	
	try {
		Class.forName(dpath);
		con=DriverManager.getConnection(url,user,password);
		ps=con.prepareStatement(SQL);
		System.out.println("enter id,fullname,email,department and branch");
		int id=sc.nextInt();
		String full_name=sc.next();
		String email=sc.next();
		String department=sc.next();
		String branch=sc.next();
		
		ps.setInt(1,id);
		ps.setString(2, full_name);
		ps.setString(3,email);
		ps.setString(4, department);
		ps.setString(5, branch);
		rs=ps.executeUpdate();
		
		System.out.println("row's added successfully");
		/*(if(rs.next()) {
			System.out.println(rs.getInt(1)+" "+rs.getString(2)+" "+rs.getInt(3));
		}else {
			InvalidCredentialException ice=new InvalidCredentialException();
			System.out.println(ice.getMessage());
		}
		*/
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
