package com.tka.july;

public class prime1 {
	void prime(int number) {
	 // Number to check
	        boolean isPrime = true;

	        if (number <= 1) {
	            isPrime = false;
	        } else {
	            for (int i = 1; i <= number ; i++) {
	                if (number % i == 0) {
	                    isPrime = false;
	                 
	                }
	            }
	        }

	        if (isPrime) {
	            System.out.println(number + " is a prime number.");
	        } else {
	            System.out.println(number + " is not a prime number.");
	        }
	    }
	}

