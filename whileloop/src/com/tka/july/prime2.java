package com.tka.july;

public class prime2 {
public void numb(int a) {
	int r=0;
 
	for(int i=1;i<=a;i++) {
		if(a%i==0) {
			r++;
		
			}
	}
	
	
		
if(r==2)	{
	System.out.println("number is prime");
		}
else {
	System.out.println("number is not prime");
}

	}
}
