package multithreading1;

import java.io.InterruptedIOException;

public class test {

	public static void main(String[] args)throws  InterruptedException{
		// TODO Auto-generated method stub
	 
		
		System.out.println("main thread statred");
	
		job2 j2=new job2();
		j2.setName("flipcard");
		job2 j1=new job2();
		j1.setName("messho");
		j2.start();
		for(int i=0;i<5;i++) {
			System.out.println("akshara");
			System.out.println("name of main :"+Thread.currentThread().getName());

		Thread.sleep(300);
		}
		System.out.println("hii");
	}
	}


