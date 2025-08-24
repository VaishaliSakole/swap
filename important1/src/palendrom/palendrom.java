package palendrom;

public class palendrom {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
int number=1001;
int sum=0;
while(number>0) {
int i=number%10;
sum=sum*10+i;
 number=number/10;
 
 System.out.println(sum);
 


}}

}
