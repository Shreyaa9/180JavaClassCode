class EmployeePoly{
    String Emp_name;

    void details(){//static binding, compile time polymorphim,
        System.out.println("Employee name is: "+ Emp_name);
    }
    void details(int salary){
        System.out.println("Employee salary is: "+ salary);
    }
     void details(String company){
        System.out.println("Employee company is: "+ company);
    }

}
class Faculty extends EmployeePoly{


    
    void details(){
        super.details();
        System.out.println("Welcome!! Faculities ");
    }
}



public class Polymorphism {
    public static void main(String[] args) {
        // EmployeePoly em =new EmployeePoly();
        // em.Emp_name="shreya";
        // em.details();
        // em.details("KIET");
        // em.details(50000);

        Faculty f= new Faculty();
        f.details();

    }

    
}
