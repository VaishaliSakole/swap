package thread2;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;


public class test_threadpools {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		 ExecutorService executor=Executors.newFixedThreadPool(4);
			
		 for(int i=0;i<10;i++) {
			 threadpools t1=new threadpools();
				executor.execute(t1);
				
			}
		 executor.shutdown();
	}
}

