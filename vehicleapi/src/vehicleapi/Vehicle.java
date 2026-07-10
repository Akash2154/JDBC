package vehicleapi;
import java.sql.*;
import java.util.Scanner;

public class Vehicle {

    public static void main(String[] args) {

        String url = "jdbc:mysql://localhost:3306/vehicles";
        String user = "root";
        String password = "2003";

        Scanner sc = new Scanner(System.in);

        try {


            Connection con = DriverManager.getConnection(url, user, password);
            System.out.println("Connection Successful");

            System.out.println("\n1. Insert Vehicle");
            
            System.out.print("Enter your choice: ");
            int choice = sc.nextInt();

            switch (choice) {

                case 1:

                    System.out.print("Enter Vehicle ID: ");
                    int id = sc.nextInt();

                    System.out.print("Enter Manufacturing m_Year: ");
                    int year = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter Model: ");
                    String model = sc.nextLine();

                    System.out.print("Enter Make: ");
                    String make = sc.nextLine();

                    String insert = "INSERT INTO vehicles(id, m_year, model, make) VALUES(?,?,?,?)";

                    PreparedStatement ps1 = con.prepareStatement(insert);

                    ps1.setInt(1, id);
                    ps1.setInt(2, year);
                    ps1.setString(3, model);
                    ps1.setString(4, make);

                    int i = ps1.executeUpdate();

                    if (i > 0)
                        System.out.println("Vehicle inserted successfully.");
                    else
                        System.out.println("Insertion failed.");

                    ps1.close();
                    break;
                    
                case 2:
                    String select = "SELECT * FROM vehicles";
                    PreparedStatement ps2 = con.prepareStatement(select);
                    ResultSet rs = ps2.executeQuery();

                    while(rs.next()) {
                        System.out.println(
                                rs.getInt("id") + "\t" +
                                rs.getInt("m_year") + "\t" +
                                rs.getString("model") + "\t" +
                                rs.getString("make"));
                    }
                    break;
                    
                case 3:
                    System.out.print("Enter Vehicle ID: ");
                    int searchId = sc.nextInt();

                    String search = "SELECT * FROM vehicles WHERE id=?";
                    PreparedStatement ps3 = con.prepareStatement(search);
                    ps3.setInt(1, searchId);

                    ResultSet rs1 = ps3.executeQuery();

                    if(rs1.next()) {
                        System.out.println("ID : " + rs1.getInt("id"));
                        System.out.println("m_Year : " + rs1.getInt("m_year"));
                        System.out.println("Model : " + rs1.getString("model"));
                        System.out.println("Make : " + rs1.getString("make"));
                    } else {
                        System.out.println("Vehicle not found.");
                    }
                    break;
                    
                case 4:
                    sc.nextLine();
                    System.out.print("Enter Make: ");
                    String searchMake = sc.nextLine();

                    String makeQuery = "SELECT * FROM vehicles WHERE make=?";
                    PreparedStatement ps4 = con.prepareStatement(makeQuery);
                    ps4.setString(1, searchMake);

                    ResultSet rs2 = ps4.executeQuery();

                    while(rs2.next()) {
                        System.out.println(
                                rs2.getInt("id") + "\t" +
                                rs2.getInt("m_year") + "\t" +
                                rs2.getString("model") + "\t" +
                                rs2.getString("make"));
                    }
                    break;
                    
                case 5:
                    System.out.print("Enter Vehicle ID to Update: ");
                    int updateId = sc.nextInt();

                    System.out.print("Enter New Year: ");
                    int newYear = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter New Model: ");
                    String newModel = sc.nextLine();

                    System.out.print("Enter New Make: ");
                    String newMake = sc.nextLine();

                    String update = "UPDATE vehicle SET year=?, model=?, make=? WHERE id=?";
                    PreparedStatement ps5 = con.prepareStatement(update);

                    ps5.setInt(1, newYear);
                    ps5.setString(2, newModel);
                    ps5.setString(3, newMake);
                    ps5.setInt(4, updateId);

                    int u = ps5.executeUpdate();

                    if(u > 0)
                        System.out.println("Vehicle updated successfully.");
                    else
                        System.out.println("Vehicle not found.");
                    break;

                case 6:
                    System.out.print("Enter Vehicle ID to Delete: ");
                    int deleteId = sc.nextInt();

                    String delete = "DELETE FROM vehicle WHERE id=?";
                    PreparedStatement ps6 = con.prepareStatement(delete);

                    ps6.setInt(1, deleteId);

                    int d = ps6.executeUpdate();

                    if(d > 0)
                        System.out.println("Vehicle deleted successfully.");
                    else
                        System.out.println("Vehicle not found.");
                    break;
                    
                default:
                    System.out.println("Invalid Choice.");
            }

            con.close();
            sc.close();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}


