package vowels;

public class count_vowels {
	private count_vowels() {}
	
	public static int countvowels(String s) {
		int countv=0;
		for(int i=0;i<s.length();i++) {
			char ch=s.charAt(i);
			if(ch=='a'||ch=='e'||ch=='i'||ch=='o'||ch=='u'||ch=='A'||ch=='E'||ch=='I'||ch=='O'||ch=='U') {
				countv++;
				System.out.println(ch);
				
			
		}
	}

	return countv;
}
}
	
		