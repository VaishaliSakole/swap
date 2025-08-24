package palendromnumber;

public class stringpalendrom {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String org_str="momfyt";
		String reverse="";
		int length=org_str.length();
		for(int i=length-1;i>=0;i--) {
			reverse=reverse+org_str.charAt(i);
		}
		if(org_str.equals(reverse)){
			System.out.println("palendrom string="+reverse);
		}
		else {
			System.out.println("string is not palendrom="+reverse);
		}
		
		}
	}
