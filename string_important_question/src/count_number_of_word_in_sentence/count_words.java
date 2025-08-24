package count_number_of_word_in_sentence;

public class count_words {
	static int countWords(String sentence) {

int count=1;
for(int i=0;i<sentence.length();i++) {
	if(sentence.charAt(i)==' '){
	count++;
}
}
return count;
	}
public static void main(String[]args) {
	String sentence="welcome to our porgrammin language";
System.out.println(countWords(sentence));
	}
	
}
