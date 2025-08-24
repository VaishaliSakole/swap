package runablemultithreading;

public class SBI extends Thread {
private static int balance=1000;
@Override
public void run() {
	for(int i=0;i<3;i++) {
	this.withdraw(200);
}
}
public synchronized static void withdraw(int amount) {
	
System.out.println(Thread.currentThread().getName()+"is trying to withdrow"+amount);
if(amount<=balance) {
	balance=balance-amount;
	System.out.println("remeaning balance:"+balance);
}
	else {
		System.out.println("insufficient balance");
		
	}
for(int i=0;i<3;i++) {
  try {
	Thread.sleep(300);
} catch (InterruptedException e) {
	// TODO Auto-generated catch block
	e.printStackTrace();
}
  System.out.println("vaishali");
	}
	
}
}
