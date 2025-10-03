import java.util.Scanner;
class BankAcc {
    double balance;

    public void deposit (double amount){
        if(amount > 0){
            balance += amount;
            System.out.println("DEPOSITED: "+amount);
        }}

    public void withdraw (double amount){
        if(amount <= balance){
            balance -= amount;
            System.out.println("WITHDRWAL: "+amount);
        }else{
            System.out.println("INSUFFICIENT BALANCE !!");
        }}
        
    public void checkBalance(){
        System.out.println("BALANCE: "+ balance);
    }
}
public class question25{
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);
        BankAcc acc = new BankAcc();
        while (true) { 
            System.out.println("1. DEPOSIT");
            System.out.println("2. WITHDRAW");  
            System.out.println("3. CHECK BALANCE");
            System.out.println("4. EXIT");
            System.out.print("ENTER YOUR CHOICE: ");
            int choice = sc.nextInt();
            switch(choice){
                case 1:
                    System.out.println("ENTER AMOUNT TO DEPOSIT: ");
                    double depositamount = sc.nextDouble();
                    acc.deposit(depositamount);
                    break;
                case 2:
                    System.out.println("ENTER AMOUNT TO WITHDERAW: ");
                    double withdrawamount = sc.nextDouble();
                    acc.withdraw(withdrawamount);
                    break;
                case 3:
                    acc.checkBalance();
                    break;
                case 4:
                    System.out.println("EXITING...");
                default:
                    System.out.println("INVALID CHOISE !!");
                    sc.close();
                    return;
            }
        }
    }
}

