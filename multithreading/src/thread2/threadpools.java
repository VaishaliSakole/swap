package thread2;

public class threadpools implements Runnable  {
	@Override
	public void run() {
		System.out.println("runable method");
		System.out.println("runable method thread name"+Thread.currentThread().getName());
		try {
			Thread.sleep(2000);
		} catch (InterruptedException e) {
			System.out.println("thread was interrupted:"+e.getMessage());
			// TODO Auto-generated catch block
//			e.printStackTrace();
		}
	System.out.println("end with runable mehtod");
	}
	

}
