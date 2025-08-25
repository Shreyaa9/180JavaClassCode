//package kiet;
//java kiet.enployeekiet;

public class enployeekiet {
    protected int id;
    public String Emp_Name;
    String Organization;
    private int salary;

    void Employee_details(){
        System.out.println("Details of kiet employees are : "+Emp_Name+" "+id+" "+Organization+" "+salary);
    }
    public static void main(String[] args) {
        enployeekiet emp=new enployeekiet();
        emp.Emp_Name="Shreya";
        emp.id=45;
        emp.Organization="KIET Ghaziabad";
        emp.salary=200000;

        emp.Employee_details();
    }
    
}
