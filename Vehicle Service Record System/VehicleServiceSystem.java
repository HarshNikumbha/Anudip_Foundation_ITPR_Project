import java.sql.*;
import java.util.Scanner;

public class VehicleServiceSystem {
    public static void main(String[] args) {

        String url = "jdbc:mysql://localhost:3306/servicedb";
        String user = "harsh";        // replace with your MySQL username
        String pass = "newpassword";    // replace with your MySQL password

        Scanner sc = new Scanner(System.in);

        try {
            // Load and register the MySQL driver
            Class.forName("com.mysql.cj.jdbc.Driver");

            // Establish database connection
            Connection con = DriverManager.getConnection(url, user, pass);
            System.out.println("✅ Database connected successfully!");

            while (true) {
                System.out.println("\n=== Vehicle Service Record System ===");
                System.out.println("1. Add Vehicle Record");
                System.out.println("2. Display All Records");
                System.out.println("3. Update Service Details");
                System.out.println("4. Delete Vehicle Record");
                System.out.println("5. Exit");
                System.out.print("Enter your choice: ");
                int choice = sc.nextInt();

                switch (choice) {
                    case 1:
                        // INSERT operation
                        System.out.print("Enter Vehicle ID: ");
                        int id = sc.nextInt();
                        sc.nextLine(); // consume newline
                        System.out.print("Enter Owner Name: ");
                        String owner = sc.nextLine();
                        System.out.print("Enter Vehicle Model: ");
                        String model = sc.nextLine();
                        System.out.print("Enter Service Date (YYYY-MM-DD): ");
                        String date = sc.next();
                        sc.nextLine();
                        System.out.print("Enter Status (Pending/Completed): ");
                        String status = sc.nextLine();

                        String insertQuery = "INSERT INTO vehicles VALUES (?, ?, ?, ?, ?)";
                        PreparedStatement psInsert = con.prepareStatement(insertQuery);
                        psInsert.setInt(1, id);
                        psInsert.setString(2, owner);
                        psInsert.setString(3, model);
                        psInsert.setString(4, date);
                        psInsert.setString(5, status);

                        int inserted = psInsert.executeUpdate();
                        System.out.println(inserted + " record inserted successfully!");
                        psInsert.close();
                        break;

                    case 2:
                        // DISPLAY operation
                        String selectQuery = "SELECT * FROM vehicles";
                        Statement stmt = con.createStatement();
                        ResultSet rs = stmt.executeQuery(selectQuery);

                        System.out.println("\nID\tOwner Name\tModel\t\tService Date\tStatus");
                        System.out.println("--------------------------------------------------------------");
                        while (rs.next()) {
                            System.out.printf("%d\t%s\t\t%s\t\t%s\t%s\n",
                                rs.getInt("id"),
                                rs.getString("owner_name"),
                                rs.getString("vehicle_model"),
                                rs.getDate("service_date"),
                                rs.getString("status"));
                        }
                        rs.close();
                        stmt.close();
                        break;

                    case 3:
                        // UPDATE operation
                        System.out.print("Enter Vehicle ID to update: ");
                        int uid = sc.nextInt();
                        sc.nextLine();
                        System.out.print("Enter new Service Date (YYYY-MM-DD): ");
                        String newDate = sc.next();
                        sc.nextLine();
                        System.out.print("Enter new Status: ");
                        String newStatus = sc.nextLine();

                        String updateQuery = "UPDATE vehicles SET service_date=?, status=? WHERE id=?";
                        PreparedStatement psUpdate = con.prepareStatement(updateQuery);
                        psUpdate.setString(1, newDate);
                        psUpdate.setString(2, newStatus);
                        psUpdate.setInt(3, uid);

                        int updated = psUpdate.executeUpdate();
                        System.out.println(updated + " record updated successfully!");
                        psUpdate.close();
                        break;

                    case 4:
                        // DELETE operation
                        System.out.print("Enter Vehicle ID to delete: ");
                        int did = sc.nextInt();

                        String deleteQuery = "DELETE FROM vehicles WHERE id=?";
                        PreparedStatement psDelete = con.prepareStatement(deleteQuery);
                        psDelete.setInt(1, did);

                        int deleted = psDelete.executeUpdate();
                        System.out.println(deleted + " record deleted successfully!");
                        psDelete.close();
                        break;

                    case 5:
                        // EXIT
                        System.out.println("🚪 Exiting... Thank you!");
                        con.close();
                        sc.close();
                        System.exit(0);

                    default:
                        System.out.println("❌ Invalid choice! Please try again.");
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
