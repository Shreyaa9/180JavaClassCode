public class exceptionExample {
    public static void main(String[] args) {
        System.out.println(1);
        System.out.println(2);
        System.out.println(3);
        System.out.println(4);
        System.out.println(100);
        System.out.println(6);
    //try se sathh either catch or finally ke skte h
        try{
            System.out.println(100/0);
            System.out.println(98);
        }
        catch(Exception e){
        System.out.println(e);
        }
        finally{
            System.out.println("yeh to execute hoga hi hoga");
        }
    }
}
 