import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import java.util.Scanner;

public class GetInformationUsingJDBC {
public static void main(String[] args) {
	Scanner sc=new Scanner(System.in);
	Connection con=null;
	CallableStatement cs=null;
	String dpath="com.mysql.cj.jdbc.Driver";
	String user="root";
	String password="Nagesh@1379";
	String url="jdbc:mysql://localhost:3306/sqlcourse";
	String sql="call insertschool(?,?,?,?,?)";
	
	try {
		//load driver
		Class.forName(dpath);
		//create connection
		con=DriverManager.getConnection(url,user,password);
		 cs=con.prepareCall(sql);
			System.out.println("enter student_id,student_name,course_id,rollnumber,password");
		cs.setInt(1, sc.nextInt());
		cs.setString(2, sc.next());
		cs.setString(3, sc.next());
		cs.setInt(4,sc.nextInt());
		cs.setString(5, sc.next());
		
	boolean res=cs.execute();
	
	if(res) {
		ResultSet rs=cs.getResultSet();
		/*ResultSetMetaData rsmd=cs.getMetaData();
		for(int i=1;i<rsmd.getColumnCount();i++) {
			if(rsmd.getColumnTypeName(i).equals("Integer")) {
				System.out.println(rs.getInt(i));
			}
			else if(rsmd.getColumnTypeName(i).equals("String")) {
				System.out.println(rs.getString(i));
			}
		}*/
		while(rs.next()) {
			//DDL 
			System.out.println(rs.getInt(1)+" "+rs.getString(2)+" "+rs.getString(3)+" "+rs.getInt(4)+" "+rs.getString(5));
		}
	}else {
		int result=cs.getUpdateCount();
		System.out.println(result+" row's affected.");
	}
		
	}
	catch(Exception e) {
		e.printStackTrace();
	}
	
	finally {
		try {
			if(con!=null) con.close();
			if(cs!=null) cs.close();
			if(sc!=null) sc.close();
		}
		catch(Exception e) {
			e.printStackTrace();
		}
	}
}
}
