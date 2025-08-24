package simple;


	
	

	public class sumof_even_degit {
	
		public static void main(String[] args) 
		{
			int number=10;
			int i;
			int evenSum = 0;
			
			for(i = 1; i <= number; i++)
			{
				if(i % 2 == 0)
				{
					evenSum = evenSum + i; 
				}
			}
			System.out.println("\n The Sum of Even Numbers upto " + number + "  =  " + evenSum);
		}
	
}