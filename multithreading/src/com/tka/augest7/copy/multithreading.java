package com.tka.augest7.copy;

import com.tka.augest6.job1;

public class multithreading {
	public static void main(String[]args)throws InterruptedException{
		System.out.println("main thread started");
		job1 j1=new job1();
		Thread t1=new Thread(j1);
		t1.setName("Amazon");
		t1.start();
		job1 j2=new job1();
		j2.setName("flipcard");
		j2.start();
		for(int i=0;i<=10;i++) {
		System.out.println("vaishanavi");
		System.out.println("main thread name:"+Thread.currentThread().getName());
Thread.sleep(1000);
		}
		System.out.println("main thread ended");
		
		
		
		
}
}