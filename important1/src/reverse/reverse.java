package reverse;

public class reverse {
	public static void main(String[] args) {
		// TODO Auto-generated method stub
 int number=1234;
 int sum=0;
 System.out.println("original number"+number);
 while(number!=0) {
 int rev=number%10;
 sum=sum*10+rev;
 number=number/10;
 System.out.println("reverse number"+sum);
// System.out.println(number);
}
}
}