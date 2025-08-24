package replace_charactor_symbol;
import java.util.*;
public class replace {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
//	    Scanner sc = new Scanner (System.in);
//	    System.out.println ("Please enter a String");
//	    String str = sc.nextLine();
//	    System.out.println ("Please enter a Character to replace space");
//	    char ch = sc.next ().charAt (0);
	  
		 String name="om sunil sakole sakole";
		   
			for(int i=0;i<name.length();i++) {
				char ch='k';
			String str=name;
		
		
		
			str = str.replace(' ', ch);
		    System.out.println (str);
////			}
//		}
		    String text = "replace all spaces";
	        String newText = text.replace(" ", "@");

	        System.out.println("Original: " + text);
	        System.out.println("Modified: " + newText);
	    }
		    
		    
		    

}
}