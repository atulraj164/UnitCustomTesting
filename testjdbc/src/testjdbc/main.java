package testjdbc;


import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class main {
    public static void main(String[] args) throws ClassNotFoundException {
    	String username="root";
    	String url="jdbc:mysql://localhost:3306/mydatabase";
    	String password="root";
    	String query="select * from employes";
    	try {
    		Class.forName("com.mysql.jdbc.Driver");
    		System.out.println("loaded sucssesfully");
    	}catch(ClassNotFoundException e) {
    		System.out.println(e.getMessage());
    	
    		
    	}
    	try {
    	Connection con=DriverManager.getConnection(url,username,password);
    	System.out.println("connection established");
    	Statement stmt = con.createStatement();
    	ResultSet rs=stmt.executeQuery(query);
    	while(rs.next()) {
    		int id=rs.getInt("id");
    		String name=rs.getString("name");
    		String jobtitle=rs.getString("jobtitle");
    		Double Salary=rs.getDouble("salary");
    		
    		System.out.println("===============");
    		System.out.println("ID: "+id);    
    		System.out.println("name: "+name);
    		System.out.println("jobTitle: "+jobtitle);
    		System.out.println("salary: "+ Salary);
    	}
    	rs.close();
    	stmt.close();
    	con.close();
    	}catch(SQLException e) {
    		System.out.println(e.getMessage());
    	}
    }
}