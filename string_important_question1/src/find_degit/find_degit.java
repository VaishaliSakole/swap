package find_degit;

public class find_degit {
	public static boolean onlydegit(String s) {
 for(int i=0;i<s.length();i++) {
	 if(!Character.isDigit(s.charAt(i))) {
		 return false;
	 }
 }
 return true;
	}
	public static void main(String[]args) {
System.out.println(onlydegit("23456"));
}
}