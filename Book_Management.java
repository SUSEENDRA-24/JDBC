package SQL_TEST;
import java.util.*;
import java.sql.*;
public class Book_Management {

    static Connection conn;
    static PreparedStatement ps;
	public static void main(String[] args) throws SQLException {
		// TODO Auto-generated method stub
		
		String url = "jdbc:mysql://localhost:3306/practice";
	    String user = "root";
	    String password = "raksha";
	    Scanner sc=new Scanner(System.in);
        int ch=0;
        try {
        	conn=DriverManager.getConnection(url,user,password);
        
        	do{
        		System.out.print("=== Book Management System ===\r\n"
            			+ "1. Add a Book\r\n"
            			+ "2. View All Books\r\n"
            			+ "3. Update a Book name\r\n"
            			+ "4. Delete a Book\r\n"
            			+ "5. Update a Book's author\r\n"
            			+"6.Exit\r\n"
            			+ "Enter your choice: ");
        		ch=sc.nextInt();
        		switch(ch) {
        		case 1:
        			System.out.println("Enter book id: ");
        			int b_id=sc.nextInt();
        			sc.nextLine();
        			System.out.print("Enter book name: ");
        			String b_name=sc.nextLine();
        			System.out.print("Enter author name: ");
        			String a_name=sc.nextLine();
        			System.out.print("Enter genre: ");
        			String genre=sc.nextLine();
        			insert(b_id,b_name,a_name,genre);
        			break;
        		case 2:
        			display();
        			break;
        		case 3:
        			System.out.println("Enter id where book details needs to be updated :");
        			int u_id=sc.nextInt();
        			sc.nextLine();
        			System.out.print("Enter name of the book to be updated in id - "+u_id+" :");
        			String name=sc.nextLine();
        			update_name(u_id,name);
        			break;
        		case 4:
        			System.out.print("Enter id to be deleted: ");
        			int id=sc.nextInt();
//        			display();
        			delete(id);
        			break;
        		case 5:
        			System.out.println("Enter id where book details needs to be updated :");
        			int ua_id=sc.nextInt();
        			sc.nextLine();
        			System.out.print("Enter author's name of the book to be updated in id - "+ua_id+" :");
        			String author=sc.nextLine();
        			update_author(ua_id,author);
        			break;
        		case 6:
        			System.out.println("Exit....");
        			break;
        		}
        	}while(ch!=6);
        	
        	
        	sc.close();
        	conn.close();
        }
        catch(SQLException e) {
        	System.out.println(e);
        }
        ps.close();
	}
    	public static void insert(int id,String b_name,String a_name,String genre) throws SQLException {
    		
//    		String query= ;
    		ps = conn.prepareStatement("Insert into Books(book_id, book_name, author, genre) VALUES(?,?,?,?)");
    		ps.setInt(1,id);
    		ps.setString(2,b_name);
    		ps.setString(3,a_name);
    		ps.setString(4,genre);
    		int r=ps.executeUpdate();
    		System.out.println(r + " row(s) inserted.");
    	}
    	public static void delete(int id) throws SQLException {
//    		String query= ;
    		ps = conn.prepareStatement("Delete from Books where book_id=?");
    		
    		ps.setInt(1,id);
    		int r=ps.executeUpdate();
    		System.out.println(r + " row(s) deleted.");
    		System.out.println();
    	}
    	static void display() throws SQLException {
    		
    		ps = conn.prepareStatement("SELECT * FROM Books");
    		
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                System.out.println(rs.getInt("book_id") + " | " +
                                   rs.getString("book_name") + " | " +
                                   rs.getString("author") + " | " +
                                   rs.getString("genre"));
                System.out.println();
            }
         
    	}
    	static void update_name(int uid, String name) throws SQLException {
//    		String query="Update Books SET book_name=? where book_id=?";
    		ps = conn.prepareStatement("Update Books SET book_name=? where book_id=?");
    		
    		ps.setInt(2, uid);
    		ps.setString(1,name);
    		int r=ps.executeUpdate();
    		System.out.println(r+ " row(s) Updated.");
    		System.out.println();
    	}
    	static void update_author(int uid, String name) throws SQLException {
//    		String query="Update Books SET author=? where book_id=?";
    		ps = conn.prepareStatement("Update Books SET author=? where book_id=?");
    		ps.setString(1,name);
    		ps.setInt(2, uid);
    		
    		int r=ps.executeUpdate();
    		System.out.println(r+ " row(s) Updated.");
    		System.out.println();
    	}
    	
	



}
