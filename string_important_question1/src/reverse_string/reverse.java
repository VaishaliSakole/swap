package reverse_string;

public class reverse {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
String s="vaishali";
String rev=" ";
for(int i=0;i<s.length();i++) {
	rev=s.charAt(i)+rev;
}
System.out.println("oraginal string="+s);
	System.out.println("reverse string="+rev);
	
	
}

}
