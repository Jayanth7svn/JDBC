```
# Payroll Management System (Java JDBC)

This is a simple Payroll Management System developed using Core Java and JDBC.
The project stores employee details and automatically calculates gross salary and net salary from the basic salary.

Gross and net salaries are calculated using predefined payroll logic and stored in the MySQL database.
The application follows a basic DAO structure for handling database operations.

Technologies used include Java, JDBC, and MySQL.
Employee details such as ID, name, basic salary, gross salary, and net salary are maintained in the database.

Project Structure:
Payroll-Management-System/
 ├── DBConnection.java        # Database connection logic||
 ├── Employee.java            # Employee model class||
 ├── PayrollDAO.java          # DAO layer for DB operations||
 ├── SalaryCalculator.java    # Salary calculation logic||
 └── MainApp.java             # Application entry point

To run the project, configure MySQL, update DB credentials, and run MainApp.java.
This project is mainly intended for learning JDBC and payroll calculation concepts.

Author: Jayanth Kumar
