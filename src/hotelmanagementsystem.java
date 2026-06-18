import java.sql.*;
import java.util.Scanner;


public class hotelmanagementsystem {
    private static final String url = "jdbc:mysql://localhost:3306/hoteldb";
    private static final String user = "root";
    private static final String password = "Admin123";
    public static void main(String[] args) throws ClassNotFoundException{
       try {
           Class.forName("com.mysql.cj.jdbc.Driver");
           System.out.println("Connecting to database...");
       }catch (ClassNotFoundException e){
           System.out.println(e.getMessage());
       }
       try{
           Connection con = DriverManager.getConnection(url , user ,password);
           while(true){
               System.out.println("Welcome to the hotel Management System....");
               System.out.println();
               System.out.println("1. reserve a room :");
               System.out.println("2. view reservations :");
               System.out.println("3. view roomnumber :");
               System.out.println("4. update reservation :");
               System.out.println("5. Delete reservation  :");
               System.out.println("0. Exit :");
               System.out.println();
               System.out.println("Enter your choice:");
               Scanner sc = new Scanner(System.in);
               int choise = sc.nextInt();
               switch (choise){
                   case 1:
                       exit();
                       System.out.println("selected room reservation -------->");
                       reservation(con , sc);
                       exit();
                       break;
                       case 2:
                           exit();
                           System.out.println("Selected view reservation -------->>");
                           viewreservations(con);
                           exit();
                           break;
                           case 3:
                               exit();
                               System.out.println("Selected view roomnumber -------->>");
                               viewroomnumber(con);
                               exit();
                               break;
                               case 4:
                                   exit();
                                   System.out.println("Selected update reservation -------->>");
                                   updatereservation(con , sc);
                                   exit();
                                   break;
                                   case 5:
                                       exit();
                                       System.out.println("selected Delete reservation -------->>");
                                       deletereservation(con , sc);
                                       exit();
                                       break;
                                       case 0:
                                           System.out.println("Goodbye");
                                           exit();
                                           break;
                   default:
                       System.out.println("Invalid choice");
                       break;
               }



           }

       } catch (SQLException e) {
           System.out.println(e.getMessage());
           System.out.println("connection failed");
       } catch (InterruptedException e) {
           throw new RuntimeException(e);
       }
    }
    public static void  reservation(Connection con , Scanner sc) throws SQLException {
        System.out.println("enter your name :");
        String name = sc.next();
        System.out.println("enter your room number :");
        int roomNumber = sc.nextInt();
        System.out.println("enter your contact number :");
        String contactNumber = sc.next();

        String sql = "INSERT INTO reservations (guest_name, room_number, contact_number) " +
                "VALUES ('" + name + "', " + roomNumber + ", '" + contactNumber + "')";

        try(Statement statement = con.createStatement()){
            int affectedrows = statement.executeUpdate(sql);
            if(affectedrows > 0){
                System.out.println("regestraion sucessfull!!!! welcome");
            }else {
                System.out.println("regestraion failed!!!!!!!");
            }

            }catch(SQLException e){
            System.out.println(e.getMessage());
        }

    }
    public  static void viewreservations(Connection con){

        System.out.println("current reservations are: ");
        String sql = "select *  from reservations;";
        try {
            Statement statement = con.createStatement();
            ResultSet rs = statement.executeQuery(sql);
            while(rs.next()){
                int reservationId = rs.getInt("reservation_id");
                String guestname = rs.getString("guest_name");
                int roomnumber = rs.getInt("room_number");
                String contactnumber = rs.getString("contact_number");
                String reservationdate = rs.getString("reservation_date") .toString();
                System.out.println(reservationId + "    ||    " + guestname + "    ||    " + roomnumber + "    ||    " + contactnumber+"    ||    " + reservationdate);

            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
    public static  void viewroomnumber(Connection con) throws SQLException {
        System.out.println("guests id: ");
        Scanner sc = new Scanner(System.in);
        int id = sc.nextInt();
        System.out.println("guest name: ");
        String guestname = sc.next();

        String sql = "SELECT room_number FROM reservations WHERE reservation_id = "
                + id + " AND guest_name = '" + guestname + "'";

        try(Statement stmt = con.createStatement()){
            ResultSet rs = stmt.executeQuery(sql);

            if(rs.next()){
                int roomnumber = rs.getInt("room_number");
                System.out.println("the reserved room number for the id " + id + " with the name " + guestname + " is " + roomnumber);
            }else{
                System.out.println("roomnumber not found");
            }
        } catch (Exception e) {
            System.out.println(e.getMessage());;
        }
    }
    public static  void updatereservation(Connection con , Scanner sc) throws SQLException {
        System.out.println("enter guest reservation id :");
        int reservationid = sc.nextInt();

        if(!reservationExists(con ,reservationid)){
            System.out.println("guest reservation id not found");
        }
        System.out.println("enter name :");
        String name = sc.next();
        System.out.println("enter contact number :");
        String contactnumber = sc.next();
        System.out.println("enter room number :");
        int roomnumber = sc.nextInt();

        String query = "UPDATE reservations SET "
                + "guest_name = '" + name + "', "
                + "room_number = '" + roomnumber + "', "
                + "contact_number = '" + contactnumber + "' "
                + "WHERE reservation_id = " + reservationid;
        try(Statement statement = con.createStatement()){
            int affectedrows = statement.executeUpdate(query);
            if(affectedrows > 0){
                System.out.println("updated sucessfully");
            }else{
                System.out.println("updated failed");
            }
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
    public static  void deletereservation(Connection con , Scanner scanner) throws SQLException {
        System.out.println("enter guest reservation id :");
        int reservationid = scanner.nextInt();

        if(!reservationExists(con , reservationid)){
            System.out.println("guest reservation id not found");
        }
        System.out.println("enter name :");
        String name = scanner.next();
        System.out.println("enter contact number :");
        String contactnumber = scanner.next();
        System.out.println("enter room number :");
        int roomnumber = scanner.nextInt();

        String query = "delete from reservations WHERE reservation_id = " + reservationid;
        try(Statement statement = con.createStatement()){
            int affectedrows = statement.executeUpdate(query);
            if(affectedrows > 0){
                System.out.println("deleted sucessfully");
            }else{
                System.out.println("delection failed failed");
            }
        }catch(SQLException e){
            System.out.println(e.getMessage());
        }
    }

    private static boolean reservationExists(Connection con, int reservationid){
        try{
            Statement stmt = con.createStatement();
            ResultSet rs = stmt.executeQuery("SELECT * FROM reservations WHERE reservation_id = " + reservationid);
            return rs.next();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }


    }
    public static void exit() throws InterruptedException{

            int i = 5;
            while (i != 0) {
                System.out.print(".");
                Thread.sleep(1000);
                i--;
            }


    }
}
