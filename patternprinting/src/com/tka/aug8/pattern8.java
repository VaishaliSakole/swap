package com.tka.aug8;

public class pattern8 {
	public static void pattern(int n) {
//		char ch='A';
		for(int i=1;i<=n;i++) {
			char ch='A';

			for(int j=1;j<=i;j++) {
				System.out.print(ch);
				ch++;
			}
			System.out.println();
//			ch++;
		}
		
	}

}
