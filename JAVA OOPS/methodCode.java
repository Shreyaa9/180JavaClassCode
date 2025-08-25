public class methodCode{
    //INSTANCE VARIABLE
    int id;
    String name;
    

    public void displayMethod(){
        System.out.println("o/p from display method");
        System.out.println("Details are: "+id+" " +name);
    }
    
    methodCode(){
        System.out.println("Details are: "+id+" " +name);
    }

    public static void main(String[] args) {
        methodCode m1=new methodCode();//M1 IS REFERENCE VARIBLE //NEW OBJ CREATE KIYA
        m1.id=101;
        m1.name="Shreya";
        m1.displayMethod();   
    }

    
}