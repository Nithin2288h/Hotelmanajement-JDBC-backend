import java.sql.*;


public class connection {
    public static void main(String[] args) throws ClassNotFoundException{

        String url = "jdbc:mysql://localhost:3306/hoteldb";
        String user = "root";
        String password = "Admin123";
       try {
           Class.forName("com.mysql.jdbc.Driver");
           System.out.println("Connecting to database...");
       }catch (ClassNotFoundException e){
           System.out.println(e.getMessage());
       }
       try{
           Connection con = DriverManager.getConnection(url , user ,password);
           System.out.println("Connected to database successfully!");
           Statement stmt = con.createStatement();
       } catch (SQLException e) {
           System.out.println(e.getMessage());
           System.out.println("connection failed");
       }
    }
}
