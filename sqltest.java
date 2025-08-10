package SQL_TEST;

import java.sql.*;
import java.util.Scanner;



public class sqltest {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/practice";
        String user = "root";
        String password = "raksha";
        Scanner sc=new Scanner(System.in);

        try {
////        	System.out.println("h");
//        	Class.forName("com.mysql.cj.jdbc.Driver");
        	
            Connection con = DriverManager.getConnection(url, user, password);
//            String query = "Select * from employee";
            		
            Statement ps = con.createStatement();
//            Insertion
//            Boolean ins=ps.execute("INSERT INTO employee (idemployee, emp_name, emp_dept, emp_pos)\r\n"
//            		+ "VALUES \r\n"
//            		+ "(26, 'Alisa', 'Java', 'Lead'),\r\n"
//            		+ "(27, 'Bob', 'SQL', 'Manager'),\r\n"
//            		+ "(28, 'Charls', 'Python', 'Associate');");
//            if(ps.getUpdateCount()>0) {
//            	System.out.println("Data upadated");
//            	   System.out.println(ps.getUpdateCount() + " Updates done");
//            }
//            else {
//            	System.out.println("Not updated");
//            }
            System.out.println("Enter the id and the name to be changed");
            ResultSet rs = ps.executeQuery("Select * from employee");
            System.out.println("list of emp_id's");
            while (rs.next()) {
//                System.out.println("list of emp_id's");
                System.out.println(rs.getString("idemployee")+" ");
            }
            int id=sc.nextInt();
            String name=sc.next();
            
            Boolean stmt=ps.execute("Update employee set emp_name='"
            		+name+"' where idemployee="+id+";");
            
//            System.out.println(stmt);
            if(ps.getUpdateCount()>0) {
            	System.out.println("Data upadated");
            	   System.out.println(ps.getUpdateCount() + " Updates done");
            }
            else {
            	System.out.println("Not updated");
            }
            
            Boolean del=ps.execute("Delete from employee where idemployee=23");
            if(ps.getUpdateCount()>0) {
            	System.out.println("Data upadated");
            	   System.out.println(ps.getUpdateCount() + " Updates done");
            }
            else {
            	System.out.println("Not updated");
            }

            rs = ps.executeQuery("Select * from employee");
//          where idemployee>=25 order by emp_name desc");

            while (rs.next()) {
                System.out.println(rs.getString("idemployee") + " - " + rs.getString("emp_name") + " works at "+ rs.getString("emp_dept") + " department as " + rs.getString(4));
            }
            System.out.println(ps.getUpdateCount() + " Updates done");
            rs.close();
            ps.close();
            con.close();
        } catch(SQLException e) {
            e.printStackTrace();
        }
    }
}

