package replace;

public class replace {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 String name="om sunil sakole sakole";
		   
			for(int i=0;i<name.length();i++) {
				
			String str=name;
			str = str.replace(' ', 'k');

			}
		 
	        String newText = name.replace(" ", "@");

	        System.out.println("Original: " +name);
	        System.out.println("Modified: " + newText);
	    }
	}	    
