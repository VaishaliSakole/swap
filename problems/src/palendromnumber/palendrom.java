package palendromnumber;

public class palendrom {

	    static int reversNumber(int num)
	    {
	        int revrse = 0;
	        while (num > 0) {
	            revrse = revrse * 10 + num % 10;
	            num = num / 10;
	        }
	        return revrse;
	    }

	    // Main function
	    
	    public static void main(String[] args)
	    {
	        int num = 100001;
	        int reverseN = reversNumber(num);
	        System.out.println("Reverse of n = " + reverseN);

	        if (num == reverseN)
	            System.out.println("Palindrome = Yes");
	        else
	            System.out.println("Palindrome = No");	    }
	


	}
