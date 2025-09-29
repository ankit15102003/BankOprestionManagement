package Com.BankManagement.entiti;

import Com.BankManagement.Account.BankAccount;

public class User {
	private String UserID;
	private String name;
	private String bankAccount;
	private String accountType;
	
	public String getUserID() {
		return UserID;
	}
	public void setUserID(String userID) {
		UserID = userID;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getBankAccount() {
		return bankAccount;
	}
	public void setBankAccount(String bankAccount) {
		this.bankAccount = bankAccount;
	}
	public String getAccountType() {
		return accountType;
	}
	public void setAccountType(String accountType) {
		this.accountType = accountType;
	}
	
	public User(String userID, String name, String bankAccount, String accountType) {
		UserID = userID;
		this.name = name;
		this.bankAccount = bankAccount;
		this.accountType = accountType;
	}
	public User() {
		super();
		// TODO Auto-generated constructor stub
	}
	@Override
	public String toString() {
		return "User [UserID=" + UserID + ", name=" + name + ", bankAccount=" + bankAccount + ", accountType="
				+ accountType + "]";
	}

	

}
