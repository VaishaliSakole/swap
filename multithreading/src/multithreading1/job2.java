package multithreading1;

public class job2 extends Thread {
public void run() {
	
	System.out.println("job2 thread");
	for(int i=0;i<10;i++) {
	System.out.println("name of job2 :"+Thread.currentThread().getName());
	System.out.println("om");
	
	try {
		Thread.sleep(500);
	} catch (InterruptedException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	}
	}
}
}


