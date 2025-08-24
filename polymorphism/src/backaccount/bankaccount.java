package backaccount;

public class bankaccount {
 private String accountnumber;
private String  accountholdername;
private double balance;
public bankaccount(String accountnumber, String accountholdername, double balance) {
	
	this.accountnumber = accountnumber;
	this.accountholdername = accountholdername;
	this.balance = balance;
}
public String getAccountnumber() {
	return accountnumber;
}
public void setAccountnumber(String accountnumber) {
	this.accountnumber = accountnumber;
}
public String getAccountholdername() {
	return accountholdername;
}
public void setAccountholdername(String accountholdername) {
	this.accountholdername = accountholdername;
}
public double getBalance() {
	return balance;
}
public void setBalance(double balance) {
	this.balance = balance;
}

void deposit(double amount) {
	if(amount>0)
	{
	System.out.println("deposit="+(balance+amount));
	}
	else {
		System.out.println("invalid deposit ");
	}
	
}
	void deposit(double amount, String mode) {
		
		System.out.println("mode="+mode);
		if(amount>0)
		{
			System.out.println("deposit="+(balance+amount));
			}
			else {
				System.out.println("invalid deposit or deposit can't be negative or zero ");
			}
		
}
	void withdraw(double amount) {
		if(amount<balance) {
		balance-=amount;
		System.out.println("remaining balance="+balance);
		}
		else if(amount<=0){
			System.out.println("amount can't be zero or negative");
		}
		else {
			System.out.println("insufficient balance");
		}
		
	}
	void withdraw(double amount,String atmlocation ) {
		System.out.println("atmlocation="+atmlocation);
		if(amount<balance) {
		balance-=amount;
		System.out.println("remaining balance="+balance);
		}
		else if(amount<=0){
			System.out.println("amount can't be zero or negative");
		}
		else {
			System.out.println("insufficient balance");
		}
		
		
	}
//	void dispinfo() {
//		System.out.println("AccountNumber="+accountnumber);
//		System.out.println("AccountHolderName="+accountholdername);
//		System.out.println("balance="+balance);
//		
//	}
	
	
	
	
}

