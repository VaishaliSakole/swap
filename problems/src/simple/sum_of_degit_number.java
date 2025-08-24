package simple;

public class sum_of_degit_number {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
int number=2863, digit, sum = 0;  

	while(number > 0)  
	{  
  
	digit = number % 10;  
	 
	sum = sum + digit;  

	number = number / 10;  
	}  
	
	System.out.println("Sum of Digits: "+sum);  
	}  
	}