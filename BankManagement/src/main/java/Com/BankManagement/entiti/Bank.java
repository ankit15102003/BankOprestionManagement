package Com.BankManagement.entiti;

import java.sql.Date;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import javax.xml.crypto.Data;

import Com.BankManagement.App;
import Com.BankManagement.Account.BankAccount;


public class Bank {
	private List<User> list=new ArrayList<User>();
	private BankAccount bankAccount=new BankAccount();
	private Scanner scanner=new Scanner(System.in);
	public void addUser(User user) {
		list.add(user);
	
	}

	public List<User> show(){
		for (User user : list) {
			System.out.println(user);
	
		}
		return list;
		
	}
	public List<User> Transection(){
		LocalTime today=LocalTime.now();
	
	      for (User user2 : list) {
	    	  
	    	  System.out.println(" UserName: "+user2.getName()+"  AccountNumber: "+  user2.getBankAccount()+" USerID:  "+    user2.getUserID()+"  TrasectionTime: "+today +"  Withdraw amount: "+bankAccount.getWthdrawAmount());
			System.out.print("___________________________________________________________________________________________________________________________________________________________________________________________________");
		}
    	
		return list;
		
		
	}
	

}
