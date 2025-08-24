package polymorphism;

public class testpolymorphism {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
polymorphism pm=new polymorphism("932829739","vaishali",293792);
polymorphism p1=new polymorphism("72837289379","vaishanavi",938729);
pm.setAccountnumber("93827983");
String a=pm.getAccountnumber();
System.out.println(a);

pm.setHoldername("vaishali");
String b=pm.getHoldername();
System.out.println(b);

pm.setBalance(29387);
double c=pm.getBalance();
System.out.println(c);


pm.deposit(2938);
pm.deposit(92387,"online");
pm.withdraw(2983);
pm.withdraw(1212,"atmmachine");
System.out.println("------------------------------------");

p1.deposit(2222);
p1.deposit(11111,"online");
p1.withdraw(2222);
p1.withdraw(1111,"atmmachine");
System.out.println("------------------------------------");
}
}
	


