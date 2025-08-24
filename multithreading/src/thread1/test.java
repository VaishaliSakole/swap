package thread1;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
public class test {
	

	public static void main(String[] args)throws InterruptedException{
		// TODO Auto-generated method stub
		 ExecutorService executor=Executors.newFixedThreadPool(1);

for(int i=0;i<2;i++) {
	threadone t1=new threadone();
	executor.execute(t1);
	
}
		
	}

}
