package occurances;

public class occurance {
	

	public static void main(String[] args) {
		
			String s="welcome to the pune maharastra";
			int totalcount=s.length();
			int totalcount_afterremove=s.replace("a","").length();
			int count=totalcount-totalcount_afterremove;
			System.out.println("number of occurrance a:="+count);
			
		}
		}
