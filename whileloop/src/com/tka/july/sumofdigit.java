package com.tka.july;

public class sumofdigit {
	public void add(int num) {
	int sum=0;
	while(num>0) {
		int r=num%10;
		sum=sum+r;
		num/=10;
	}
	System.out.println(sum);

}
}