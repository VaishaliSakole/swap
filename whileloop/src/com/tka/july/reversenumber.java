package com.tka.july;

public class reversenumber {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
	       int number = 12345;
	        int reverse = 0;

	        while (number > 0) {
	            int digit = number % 10;
	            reverse = reverse * 10 + digit;
	            number /= 10;
	        }

	        System.out.println("Reversed number: " + reverse);
	    }
	}
