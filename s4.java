import java.util.*;

class Bank{
    String accHolder;
    int accNumber;
    int withdrawAmout;
    int BalanceAmout;

    public void getDetails(){
        Scanner ab = new Scanner(System.in);
        System.out.println("Enter Accout Holder Name: ");
        accHolder = ab.next();
        System.out.println("Enter Accout Number: ");
        accNumber = ab.nextInt();
        System.out.println("Enter withdraw Amout: ");
        withdrawAmout = ab.nextInt();
        System.out.println("Enter Balance Amout: ");
        BalanceAmout = ab.nextInt();
    }

    public void deposit(){
        int depositAmout;
        Scanner ab = new Scanner(System.in);
        System.out.println("Enter Deposite Amout: ");
        depositAmout = ab.nextInt();
        BalanceAmout = BalanceAmout + depositAmout;
    }

    public void withdraw(){
        if(withdrawAmout > BalanceAmout){
            System.out.println("Insufficient Balance");
        }
        else{
            BalanceAmout = BalanceAmout - withdrawAmout;
            System.out.println("Balance after withdraw: " + BalanceAmout);
        }
    }

    public void display(){
        System.out.println("Accout Holder Name: " + accHolder);
        System.out.println("Balance Amount: " + BalanceAmout);
    }
}
    public class s4{
        public static void main(String[] args){
            Bank b = new Bank();
            b.getDetails();
            b.deposit();
            b.withdraw();
            b.display();
        }
    }
