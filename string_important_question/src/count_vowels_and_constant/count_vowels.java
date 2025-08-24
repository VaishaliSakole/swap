package count_vowels_and_constant;

public class count_vowels {
	private count_vowels() {}
	
	public static int countvowels(String s) {
		int countv=0;
		int countc=0;
		for(int i=0;i<s.length();i++) {
			char ch=s.charAt(i);
			if(ch=='a'||ch=='e'||ch=='i'||ch=='o'||ch=='u'||ch=='A'||ch=='E'||ch=='I'||ch=='O'||ch=='U') {
         
			countv++;
	System.out.println("vowel="+ch);

		}
			else {
				countc++;
				System.out.println("constant="+ch);
				System.out.println("total number of constant="+countc);
			}
		
	}
		return countv;
	}
}


