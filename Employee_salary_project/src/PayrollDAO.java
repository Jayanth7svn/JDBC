import java.sql.*;

public class PayrollDAO{

    Connection con = DBConnection.getConnection();

    // Add Employee
    public void addEmployee(Employee emp){
        try{
            String sql="insert into employee values (?,?,?,?,?,?)";
            PreparedStatement ps=con.prepareStatement(sql);

            double basic=emp.getBasicSalary();
            double gross=SalaryCalculator.calculateGross(basic);
            double net=SalaryCalculator.calculateNet(basic);

            ps.setInt(1,emp.getEmpId());
            ps.setString(2,emp.getName());
            ps.setString(3,emp.getDepartment());
            ps.setDouble(4,basic);
            ps.setDouble(5,gross);
            ps.setDouble(6,net);
            ps.executeUpdate();
            System.out.println("Employee added successfully...");

        } catch(Exception e){
            e.printStackTrace();
        }
    }
    // Update Salary
    public void updateSalary(int empId,double newBasic){
        try{
            double gross=SalaryCalculator.calculateGross(newBasic);
            double net=SalaryCalculator.calculateNet(newBasic);

            String sql="Update employee set basic_salary=?, gross_salary=?, net_salary=? where emp_id=?";
            PreparedStatement ps=con.prepareStatement(sql);

            ps.setDouble(1,newBasic);
            ps.setDouble(2,gross);
            ps.setDouble(3,net);
            ps.setInt(4,empId);

            int rows=ps.executeUpdate();

            if (rows>0)
                System.out.println("Salary updated successfully.");
            else
                System.out.println("Employee not found.");

        }catch(Exception e){
            e.printStackTrace();
        }
    }
    // Delete Employee
    public void deleteEmployee(int empId){
        try{
            String sql="Delete from employee where emp_id=?";
            PreparedStatement ps=con.prepareStatement(sql);
            ps.setInt(1,empId);

            int rows=ps.executeUpdate();
            if (rows>0)
                System.out.println("Employee deleted.");
            else
                System.out.println("Employee not found.");

        }catch(Exception e){
            e.printStackTrace();
        }
    }
    // Display Payroll Report
    public void displayPayroll(){
        try{
            Statement st=con.createStatement();
            ResultSet rs=st.executeQuery("select * from employee");

            System.out.println("\nID    Name   Dept      Basic    Gross       Net");
            System.out.println("------------------------------------------------");

            while(rs.next()){
                System.out.println(
                    rs.getInt("emp_id")+"  "+rs.getString("name") +"  "+rs.getString("department") +"  "+
                    rs.getDouble("basic_salary")+"  "+rs.getDouble("gross_salary")+"  "+rs.getDouble("net_salary"));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
