
public class sumofnumber {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
int num=12345;
int sum=0;
while(num>0) {
	int r=num%10;
	sum=sum+r;
	num/=10;
}
System.out.println(sum);


}
}