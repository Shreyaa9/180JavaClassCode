public class employeefinal {
    int emp_id;
    final String organization="kiet";
    
    void details(){
        System.out.println("ID is: "+emp_id+" Organization is: "+organization);
    }
    public static void main(String[] args) {
        employeefinal es=new employeefinal();
        es.emp_id=12; 
        //es.organization="abes"; //\final likha h to wahi print hoga + ham ispe kuch assigh ni kr skte h 
        es.details();

    }
}
