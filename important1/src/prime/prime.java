package prime;

public class prime {

static boolean isPerfect(int number) {
	if(number<=1)
	return false;
	for(int i=2;i<number/2;i++) 
		if(number%i==0) 
			return false;
		
		return true;
	}
	public static void main(String args[]){
if(isPerfect(12)) 
	System.out.println("prime ");

else 
	System.out.println("not a prime number");

	
}
}