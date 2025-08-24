package arithmaticoperator;

public class arithmatic_operator {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
	int number=10;
	boolean b=true;
	if(number<=1) {
		 b=false;
		 
	}
	for(int i=2;i<=number;i++) {
	if(number%10==0) {
	b=false;
	}
	
	
	}
	
	if(b) {
		System.out.println("number is prime");
	}
	else {
		System.out.println("number is not a prime nubmber");
	}
	}
}