interface Institute{
     void register();
     void infrastructure();
     void students();
     void staf();
    // void medicalFacility(){
    //     System.out.println("Medical facilities are optional");
    // }//concrete method
    


static void staticConcreate(){
    System.out.println("Static concrete method inside interface");
}
default void defConcreate(){
    privateConcreate();
    System.out.println("default concrete method inside interface");
}
private void privateConcreate(){
    System.out.println("private concrete method inside interface");
}
}


class ABES implements Institute{
    public void register(){//default h yeh sb and upr wala public to hame isko bhi sbko public krna padega!! 
        System.out.println("Kiet is registered with AKTU");
    }
    public void infrastructure(){
        System.out.println("Kiet has digital classrooms and labs");
    }
    public void students(){
        System.out.println("admission through counselling ");
    }
    public void staf(){
        System.out.println("kiet has well trained staff");
    }
    
}


public class InterfaceExample {
    public static void main(String[] args) {
        Institute cg;
        cg=new ABES();
        cg.register();
        cg.infrastructure();
        //cg.medicalFacility();
        cg.staf();
        cg.students();
        Institute.staticConcreate();
        cg.defConcreate();
    }
}
