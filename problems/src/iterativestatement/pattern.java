package iterativestatement;

public class pattern {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
//		      int i, j;
//		      for(i=0; i<5; i++)
//		      {
//		         for(j=0; j<=i; j++)
//		         {
//		            System.out.print(" *");
//		         }
//		         System.out.print("\n");
//		      }
//		   }
//		}

int row=5, i, j;

for(i=0; i<row; i++)
{
   for(j=i; j<row; j++)
      System.out.print("* ");
   System.out.print("\n");
}
}
}