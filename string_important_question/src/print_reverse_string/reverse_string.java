package print_reverse_string;

public class reverse_string {
//	private reverse_string() {}
//	public static int reverse(String s) {

	public static void main(String[] args) {
		
		// TODO Auto-generated method stub
String oraginal="Hello";
String reverse="";
for(int i=0;i<oraginal.length();i++) {
	reverse=oraginal.charAt(i)+reverse;
	

}
System.out.println("reverse string="+reverse);
	}
}

