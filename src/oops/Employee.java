package oops;

import java.util.Date;
public class Employee {
    static String companyName;
    int  empId;
    String empName;
    String designation;
    double salary;
    Date dateOfJoining;

    public  Employee() {  //special method   Default
        System.out.println("Employee Default Constructor");
    }
    public Employee(String msg){
        this();
        System.out.println(msg);
    }
    public Employee(int empId, String empName, String designation, double salary, Date dateOfJoining) {
          this("I am from Employee Para Constructor");
          System.out.println("Employee Para Constructor");
          this.empId=empId;
          this.empName=empName;
          this.designation=designation;
          this.salary=salary;
          this.dateOfJoining=dateOfJoining;
    }
    public Employee(Employee emp){
        this.empId=emp.empId;
        this.empName=emp.empName;
        this.designation=emp.designation;
        this.salary=emp.salary;
        this.dateOfJoining=emp.dateOfJoining;
    }
    public void doWork(){
        System.out.println("Employee doWork");
        String companyName="Congruent Solutions";
        Employee.companyName="Qantler tech";
        System.out.println(companyName); //
        System.out.println(Employee.companyName); //null
        System.out.println(this.empId);
        System.out.println(this.empName);
        System.out.println(this.designation);
    }

    public static void staticMethod(){
         Employee demEmp=new Employee();
         demEmp.doWork();
         System.out.println(companyName);
         System.out.println("Employee static Method");
    }



}
