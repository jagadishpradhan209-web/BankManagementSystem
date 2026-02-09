import java.sql.Connection;
import java.sql.DriverManager;
import java.util.Scanner;

public class Main {

    public static Connection getConnection() throws Exception {
        Class.forName("com.mysql.cj.jdbc.Driver");
        return DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/bank",
                "root",
                "Jaga@209"
        );
    }

    public static void main(String[] args) {
        try {
            bank b = new bank();
            Scanner sc = new Scanner(System.in);

            System.out.println("1.Insert  2.Display  3.Update  4.Delete");
            System.out.print("Enter choice: ");
            int choice = sc.nextInt();

            if (choice == 1) b.insertCustomer();
            else if (choice == 2) b.displayCustomer();
            else if (choice == 3) b.updateCustomer();
            else if (choice == 4) b.deleteCustomer();
            else System.out.println("Invalid choice");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
