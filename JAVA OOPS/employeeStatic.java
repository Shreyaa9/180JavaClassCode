public class employeeStatic {
    int emp_id;
    static String organization;
    static{
        organization="kiet";
    }
    static void staticmethod(){
        System.out.println("static methodd!!");
    }
    void details(){
        System.out.println("ID is: "+emp_id+" Organization is: "+organization);
    }
    public static void main(String[] args) {
        employeeStatic.organization="kiet";
        employeeStatic es=new employeeStatic();
        es.emp_id=12;
        //es.organization="kiet"; EK HI BAAR LOAD HOGA AND DIRECT CLASS SE ACCESS HO JATA H YE 
        es.details();

        employeeStatic es2=new employeeStatic();
        es2.emp_id=102;
        //es2.organization="kiet";
        es2.details();
        staticmethod();

//static -> constructor ->method                                kisko phle phn lgta h

    }
    
}
