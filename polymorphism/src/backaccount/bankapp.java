package backaccount;

public class bankapp {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
bankaccount ba=new bankaccount("uoeiehf","29skdh",9237);
bankaccount b1=new bankaccount("uoeiehf","29skdh",9237);
ba.setAccountnumber("7744939664");
 String a=ba.getAccountnumber();

ba.setAccountholdername("vaishali sakole");
 String b=ba.getAccountholdername();


ba.setBalance(1000000);
 double c=ba.getBalance();

 System.out.println("AccountNumber="+a);
	System.out.println("AccountHolderName="+b);
	System.out.println("balance="+c);
	
//ba.dispinfo();

ba.deposit(10);
ba.deposit(10,"cash");
ba.withdraw(1000);
ba.withdraw(2000,"latur");
System.out.println("------------------------------------------------------------");

b1.setAccountnumber("7448259771");
 String X=b1.getAccountnumber();

b1.setAccountholdername("Vaishnavi sakole");
 String Y=b1.getAccountholdername();

b1.setBalance(80000);
double Z=b1.getBalance();
System.out.println("AccountNumber="+X);
	System.out.println("AccountHolderName="+Y);
	System.out.println("balance="+Z);

//b1.dispinfo();
b1.deposit(2000);
b1.deposit(1000,"cheq");
b1.withdraw(450);
b1.withdraw(600,"pune");



	}
	}

