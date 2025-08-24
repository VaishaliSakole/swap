package amstrong;

public class amstrong {

	
void arms() {
	int i=100,arm;
	System.out.println("amstorng number between ");
	while(i<1000) {
		arm=armstrongOrNot(i);
		if(arm==i)
			
		System.out.println(i);
		i++;
		
	}
	
}
static int armstrongOrNot(int num)
{
	int x,a=0;
	while(num!=0)
	{
		x=num%10;
		a=a+(x*x*x);
		num/=10;
	}
	return a;

	}

}
