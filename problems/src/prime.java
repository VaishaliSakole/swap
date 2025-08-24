
public class prime {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
int a=4;
boolean b=true;
	if(a<=1) {
	b= false;
	}
	for(int i=2;i<=a/2;i++) {
		if(a%i==0) {
			b=false;
		}
			
		}
	
if(b) {
	System.out.println("it is prime");
}
else {
	System.out.println("it is not a prime number");
}
}
}