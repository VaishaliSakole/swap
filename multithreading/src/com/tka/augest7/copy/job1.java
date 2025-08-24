package com.tka.augest7.copy;

public class job1 implements Runnable{
@Override
public void run() {
	System.out.println("job1 thread Statred");
	for(int i=0;i<=10;i++) {
	System.out.println("main thread name:"+Thread.currentThread().getName());
	System.out.println("vaishali");
	try {
		Thread.sleep(500);
	}
	catch(InterruptedException e) {
		e.printStackTrace();
	}
	}
	

		System.out.println("main Thread Name:"+Thread.currentThread());
		
}
}