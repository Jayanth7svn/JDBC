public class Employee{

    private int empId;
    private String name;
    private String department;
    private double basicSalary;

    public Employee(int empId,String name,String department,double basicSalary){
        this.empId=empId;
        this.name=name;
        this.department=department;
        this.basicSalary=basicSalary;
    }

    public int getEmpId(){
        return empId;
    }

    public String getName(){
        return name;
    }

    public String getDepartment(){
        return department;
    }

    public double getBasicSalary(){
        return basicSalary;
    }
}
