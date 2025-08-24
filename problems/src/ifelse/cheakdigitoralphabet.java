package ifelse;

public class cheakdigitoralphabet {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		   char cha = 76;
		   
		 
		 if (cha <=0 && cha >=90){
			        System.out.println(" Alphabet ");
		 }
			    // CHECKING FOR DIGITS
			    else if (cha >= 48 && cha <= 57)
			       System.out.println(" Digit ");

			    // OTHERWISE SPECIAL CHARACTER
			    else
			       System.out.println(" Special Character ");
			}
		  }
	
