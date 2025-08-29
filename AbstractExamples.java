abstract class college{
    abstract void register();
    abstract void infrastructure();
    abstract void students();
    abstract void staf();
    void medicalFacility(){
        System.out.println("Medical facilities are optional");
    }//concrete method
    
}
class KIETT extends college{
    void register(){
        System.out.println("Kiet is registered with AKTU");
    }
    void infrastructure(){
        System.out.println("Kiet has digital classrooms and labs");
    }
    void students(){
        System.out.println("admission through counselling ");
    }
    void staf(){
        System.out.println("kiet has well trained staff");
    }
    void medicalFacility(){
        System.out.println("kiet has its own nakli doctor joki weekends p toh hota hi nhi h available");
    }
}


public class AbstractExamples {
    public static void main(String[] args) {
        college cg;
        cg=new KIETT();
        cg.register();
        cg.infrastructure();
        cg.medicalFacility();
        cg.staf();
        cg.students();
    }
    
}
