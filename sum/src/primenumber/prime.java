package primenumber;

public class prime {

 void prim(int num) {
	 int r=0;
	 for(int i=1;i<=num;i++) {
		 if(num%i==0) {
			r++;
		
		 }
	 }
		 if(r==2) {
			 System.out.println("number is prime");
		 }
	 }
 
}
