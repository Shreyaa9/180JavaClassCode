import java.util.Scanner;

class EmployeeEncap{
    private int Account_balance;
    private int upi_pin=10000;

    public void setBalance(int Balance){
        Scanner sc= new Scanner(System.in);
        System.out.println("please enter upi pin: ");
        int pin=sc.nextInt();
        if(pin==upi_pin){
            Account_balance=Balance;
            System.out.println("congrats salary is credited");
        }
        else{
            System.out.println("salary not credited");
        }
    }
    public int getBalance(){
        Scanner sc= new Scanner(System.in);
        System.out.println("to know thw available balance enter your pin:");
        int pin=sc.nextInt();
        if(pin==upi_pin){
            System.out.println("Available balance is: "+ Account_balance);
        }
        return -1;
    }
   
}
public class encapsulation{
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        EmployeeEncap ee=new EmployeeEncap();
        ee.setBalance(90000);
        ee.getBalance();
    }
   
   
}
