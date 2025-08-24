package com.tka.july10;

public class countnumber {

	void countnum(int number) {
		int sum=0;
		while(number>0) {
			int r=number%10;
			sum=sum+r;
			number/=10;
		}
		System.out.println(sum);


		}
		}

