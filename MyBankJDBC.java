import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Scanner;

public class MyBankJDBC {
public static void main(String[] args) {
	Scanner sc=new Scanner(System.in);
	Connection con=null;
	PreparedStatement ps1=null;
	PreparedStatement ps2=null;
	int rs1=0;
	int rs2=0;
	String dpath="com.mysql.cj.jdbc.Driver";
	String user="root";
	String password="Nagesh@1379";
	String url="jdbc:mysql://localhost:3306/sqlcourse";
	String SQL1="UPDATE student SET salary =salary-? where rollnumber=? and password=?";
	String SQL2="UPDATE student SET salary =salary+? where rollnumber=?";
	
	try {
		Class.forName(dpath);
		con=DriverManager.getConnection(url,user,password);
		ps1=con.prepareStatement(SQL1);
		ps2=con.prepareStatement(SQL2);
		con.setAutoCommit(false);
		System.out.println("Enter salary,rollnumber,pwd: ");
		int salary=sc.nextInt();
		String rollnumber=sc.next();
		String pwd=sc.next();

		System.out.println("Enter rollnumber: ");
		String rollnumber2=sc.next();
		ps1.setInt(1, salary);
		ps1.setString(2,rollnumber);
		ps1.setString(3, pwd);
		ps2.setInt(1, salary);
		ps2.setString(2, rollnumber2);
		rs1=ps1.executeUpdate();
		rs2=ps2.executeUpdate();
		con.commit();
		System.out.println((rs1+rs2)+" row updated..............");
	}
	catch(Exception e) {
		try {
			con.rollback();
		} catch (SQLException e1) {
			// TODO Auto-generated catch block
			e1.printStackTrace();
		}
		e.printStackTrace();
	}
	finally {
		try {
			if(con!=null) con.close();
			if(ps1!=null) ps1.close();
			if(ps2!=null) ps2.close();
			if(sc!=null) sc.close();
			
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
}
}
