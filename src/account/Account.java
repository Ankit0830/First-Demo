
package account;
import java.util.Scanner;

class AccountTest
{
    public long account;
    public String name;
    public double balance;
    
    public double deposit(double amt)
    {
        balance += amt;
        return balance;
    }
    
    public double withdraw(double amt)
    {
        if(amt <= balance)
        {
             balance -= amt;
        }
        else 
        {
            System.out.print("Insufficient balance ");
        }
        return balance;
            
    }
    
    public void display()
    {
        System.out.println("Account No. : " + account);
        System.out.println("Account Holder Name : "+ name);
        System.out.println("Account Balance : "+ balance);
    }
}

public class Account {

    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
        
        AccountTest at = new AccountTest();
        at.account = 1042574545;
        at.balance = 15000;
        at.name = "Ansh";
        
        
        
        System.out.println("Initial Deatails without any operation_________________________");
        at.display();
        
        System.out.print("Enter Amount to Deposit : ");
        double depositAmt = sc.nextDouble();
        at.deposit(depositAmt);
        
        System.out.println("After Deposit________________________________________");
        at.display();
        
         System.out.print("Enter Amount to Withdraw : ");
        double withdrawAmt = sc.nextDouble();
        at.withdraw(withdrawAmt);
        
        System.out.println("After Withdrow_______________________________________");
        at.display();

    }
    
}
