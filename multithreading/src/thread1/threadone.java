package thread1;

public class threadone implements Runnable {
	public void run() {
		System.out.println("thread pool is running");
	
	try {
		Thread.sleep(200);
	} catch (InterruptedException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	}
	System.out.println("thred pool finish");
	}
	

}

