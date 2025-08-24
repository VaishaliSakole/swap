package count_number_of_word_in_sentence;

public class number_of_word {
static int countword(String sentence) {
	int count=1;
	for(int i=0;i<sentence.length();i++) {
		if(sentence.charAt(i)==' ') {
		count++;
		
		
	}
	
}
return count;
}
public static void main(String[]args) {
	String sentence=("welcome tho the proram");
	System.out.println(countword(sentence));
}
}
