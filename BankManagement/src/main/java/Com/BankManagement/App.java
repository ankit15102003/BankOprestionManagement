package Com.BankManagement;

import java.nio.channels.NonWritableChannelException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import Com.BankManagement.Account.BankAccount;
import Com.BankManagement.entiti.Bank;
import Com.BankManagement.entiti.User;

/**
 * Hello world!
 *
 */
public class App 
{

	   
	    // alredy amount stored 500 in account
	  static double withdraw;
	 
    public static void main( String[] args )
    {
   Scanner scanner=new Scanner(System.in);
	 Bank bank=new Bank();
	 BankAccount bankAccount=new BankAccount();
	 double amount=500;
       while(true) {
    	   System.out.print("enter 1 to add user");
    	   System.out.println("enter 2 show user");
    	   System.out.println("enter 3 to deposit");
    	   System.out.println("enter 4 to withdraw amount");
    	   System.out.println("enter 5 to get transection history");
    	   System.out.println("enter the choice");
    	   int choie=scanner.nextInt();
    	   switch (choie) {
		case 1:
			
			System.out.println("enter the id");
			String id=scanner.next();
			System.out.println("enter the UserName");
			String name=scanner.next().toUpperCase();
			System.out.println("enter the User AccountNumber");
			String number=scanner.next();
			System.out.print("enter the BankType linke (Saving ,Current Accounnt)");
			String Actype=scanner.next().toUpperCase();
			
	
			bank.addUser(new User(id,name,number,Actype));
			break;
		case 2:
			bank.show();
			break;
					case 3:
						System.out.println("enter the amount");
						double deposit=scanner.nextDouble();
						System.out.println("Amount  Sucessfully deposit  "+deposit);
						bankAccount.deposit(amount+deposit);
						continue;
            case 4:
                            
            	System.out.println("enter the amount to withdraw");
            	 withdraw=scanner.nextDouble();
            		bankAccount.withdraw(withdraw);
                	
                	
		          	break;
            	case 5:
            		bank.Transection();
            		
            		break;
		default:
			System.out.println("______________ENTER THE VALID CHOICE PLEASE______________ ");
			break;
		}
    	          }
    }
}
