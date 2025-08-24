package thread_pool;

public class threadpool implements Runnable{
public void run() {
	System.out.println("thread pool is running");
	System.out.println("thread pool is running in thread");
	try {
		Thread.sleep(200);
	} catch (InterruptedException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	}
	System.out.println("Thread pool has finished running");
}
}
