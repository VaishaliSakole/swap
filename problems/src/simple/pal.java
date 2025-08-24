package simple;

public class pal {
	 static int reversenumber(int num) {
	 int reverse=0;
	 while(num>0) {
		 reverse=reverse*10+num%10;
		 num=num/10;
	 }
	 return reverse;
	 }
	 
	 public static void main(String[]args) {
	 int num=1111111;
	 int reversenum=reversenumber(num);
	 if(reversenum==num) {
		 System.out.println("number is palendrom="+reversenum);
		 
	 }
	 else {
		 System.out.println("number is not palendrom="+reversenum);
	 }
	 }
}
 