
public class copy_constructer {
    int id;
    String name;
    copy_constructer (int i,String emp_name){
        id=i;
        name=emp_name;

    }
    copy_constructer(copy_constructer c1){//deep constructor
        id=c1.id;
        name=c1.name;

    }
    void printdetails(){
            System.out.println("details of employee are: "+ id+" "+name);
        }

    public static void main(String[] args) {
        copy_constructer c =new copy_constructer(10,"Shreya");
        c.printdetails();

        copy_constructer copy =new copy_constructer(c);
        copy.printdetails();//jb hmne koi values change ni ki tb
        copy.id=100;
        copy.name="sakshi";
        System.out.println("change values are: ");
        copy.printdetails();//copy wale m values are diff from c kyuki beech m chnage kr diya h
        c.printdetails();



        // copy_constructer copy;
        // copy=c;(ref change kr diya gya no new things formed)
        // copy.id=2;
        // copy.name="khushi";
        // System.out.println("changed details: ");
        // copy.printdetails();
        // c.printdetails(); // ye dono same ho gyi ek sath c &copy wala


    }
    
}
