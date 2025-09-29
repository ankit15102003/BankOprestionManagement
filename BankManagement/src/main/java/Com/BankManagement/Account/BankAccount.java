package Com.BankManagement.Account;

public class BankAccount implements Account{
    
	private String accountNumber;
	private static double blance;
	private static double WthdrawAmount;
	public static double getWthdrawAmount() {
		return WthdrawAmount;
	}
	public static void setWthdrawAmount(double wthdrawAmount) {
		WthdrawAmount = wthdrawAmount;
	}
	public String getAccountNumber() {
		return accountNumber;
	}
	public void setAccountNumber(String accountNumber) {
		this.accountNumber = accountNumber;
	}
	public double getBlance() {
		return blance;
	}
	public void setBlance(double blance) {
		this.blance = blance;
	}

	public BankAccount() {
		// TODO Auto-generated constructor stub
	}
	@Override
	public void deposit(double amount) {
	
		if (amount>0) {
			blance=blance+amount;
			System.out.println("TOTAL Blance :-   "+blance);
		
			
		}else {
			
				System.out.println("invalid ammount ");
		
		}
		
	}
	@Override
	public void withdraw(double money) {
		WthdrawAmount=money;
		if (WthdrawAmount>0 && WthdrawAmount<=blance) {
			blance=blance-WthdrawAmount;
			System.out.println(" Withdaraw Amount"+ WthdrawAmount);
			System.out.println("total blance "+blance);
			System.out.println();
			
		}
		else {
			System.out.println("insficent blance");
		}
	}
}

