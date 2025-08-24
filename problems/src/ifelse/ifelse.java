package ifelse;

public class ifelse {

	public static void main(String[] args) {

		   int num = 1234, sum= 0;
		    
		    System.out.println("Original Number: " + num);
		    while(num != 0) {
		      
		      int a = num % 10;
		      sum = sum * 10 +a;

		      num=num/10;
		    }

		    System.out.println("Reversed Number: " + sum);
		  }
		}