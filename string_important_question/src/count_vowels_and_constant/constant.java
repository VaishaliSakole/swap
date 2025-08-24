package count_vowels_and_constant;

public class constant {
	private constant(){}
	public static int countconstant(String s) {
		int count=0;
		for(int i=0;i<s.length();i++) {
			char ch=s.charAt(i);
			if(ch!='a'&&ch!='e'&&ch!='i'&&ch!='o'&&ch!='u'&&ch!='A'&&ch!='E'&&ch!='I'&&ch!='O'&&ch!='U') {
//				
				count++;
				System.out.println(ch);
			}
		
		
		
		
	}
return count;
}
}