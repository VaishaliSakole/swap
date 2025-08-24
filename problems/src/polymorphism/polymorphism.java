package polymorphism;

public class polymorphism {
private String accountnumber;
private String holdername;
private double balance;
public polymorphism(String accountnumber, String holdername, double balance) {
	super();
	this.accountnumber = accountnumber;
	this.holdername = holdername;
	this.balance = balance;
}
public String getAccountnumber() {
	return accountnumber;
}
public void setAccountnumber(String accountnumber) {
	this.accountnumber = accountnumber;
}
public String getHoldername() {
	return holdername;
}
public void setHoldername(String holdername) {
	this.holdername = holdername;
}
public double getBalance() {
	return balance;
}
public void setBalance(double balance) {
	this.balance = balance;
}

void deposit(double amount) {
	balance+=amount;
	System.out.println("deposit="+balance);
}
void deposit(double amount,String mode) {
	System.out.println("mode="+mode);
	balance+=amount;
	System.out.println("deposit="+balance);

	
}
void withdraw(double amount) {
	balance-=amount;
	System.out.println("remaining balance="+balance);
}
void withdraw(double amount,String atmlocation) {
	System.out.println(atmlocation);
	balance=-amount;
	System.out.println("remaining balance="+balance);
}
}
