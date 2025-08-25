public class employeefinal {
    int emp_id;
    final String organization="kiet";
    
    void details(){
        System.out.println("ID is: "+emp_id+" Organization is: "+organization);
    }
    public static void main(String[] args) {
        employeefinal es=new employeefinal();
        es.emp_id=12;
        //es.organization="abes"; //EK HI BAAR LOAD HOGA AND DIRECT CLASS SE ACCESS HO JATA H YE 
        es.details();

    }
}
