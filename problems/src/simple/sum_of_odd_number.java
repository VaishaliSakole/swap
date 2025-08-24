package simple;

public class sum_of_odd_number {

	
public static void main(String[] args) 
{
	int number=10;
	int i;
	int oddsum = 0;
	
	for(i = 1; i <= number; i++)
	{
		if(i % 2 == 1)
		{
			oddsum = oddsum + i; 
		}
	}
	System.out.println("\n The Sum of Even Numbers upto " + number + "  =  " + oddsum);
}

}
