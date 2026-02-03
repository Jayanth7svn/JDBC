import java.sql.*;
import java.util.Scanner;

public class MainApp{
    public static void main(String[] args){
    	    Connection con=DBConnection.getConnection();
    	    if (con!=null)
    	        System.out.println("Connected Successfully");
    	    else
    	        System.out.println("Connection Failed");


        PayrollDAO dao=new PayrollDAO();
        Scanner sc=new Scanner(System.in);

        while(true){
            System.out.println("\n===== EMPLOYEE PAYROLL SYSTEM =====");
            System.out.println("1. Add Employee");
            System.out.println("2. Update Salary");
            System.out.println("3. Delete Employee");
            System.out.println("4. Display Payroll Report");
            System.out.println("5. Exit");
            System.out.print("Enter choice: ");

            int choice = sc.nextInt();

            switch(choice){

                case 1:
                    System.out.print("Enter ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Department: ");
                    String dept = sc.nextLine();

                    System.out.print("Enter Basic Salary: ");
                    double salary = sc.nextDouble();

                    Employee emp = new Employee(id,name,dept,salary);
                    dao.addEmployee(emp);
                    break;

                case 2:
                    System.out.print("Enter Employee ID: ");
                    int uid = sc.nextInt();

                    System.out.print("Enter New Salary: ");
                    double newSal = sc.nextDouble();

                    dao.updateSalary(uid,newSal);
                    break;

                case 3:
                    System.out.print("Enter Employee ID: ");
                    int did = sc.nextInt();
                    dao.deleteEmployee(did);
                    break;

                case 4:
                    dao.displayPayroll();
                    break;

                case 5:
                    System.out.println("Thank you!");
                    System.exit(0);

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}