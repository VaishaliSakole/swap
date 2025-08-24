package remove_of_all_duplicate_character;

public class test {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 String s = "geeks for geeks";
	        String ans = "";
	
	        for (int i = 0; i < s.length(); i++) {
	            char temp = s.charAt(i);
	     
	            if (temp != ' ') {
	               
	                if (ans.indexOf(temp) <= -1) {
	                    ans = ans + temp;
	                }
	            }
	           
	            else {
	                ans = ans + ' ';
	            }
	        }
	      
	        ans = ans.trim();
	        System.out.println("Output : " + ans);
	    }
	
	
}
