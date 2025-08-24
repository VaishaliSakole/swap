package factorial;

public class factorial {

void fact() {
		
	    int num = 6,
	    i = 1;
	    int factorial = 1;
	    while(i <= num)
	    {
	    	System.out.println(i);
	        factorial=factorial*i;
	        i++;
	    }
	    System.out.printf("Factorial of %d = %d", num, factorial);
	}
}
	
