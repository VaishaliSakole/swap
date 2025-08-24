package anagram;

import java.util.Arrays;

public class anagram {
 static boolean areanagram(char[]str1,char[]str2) {
	int n1=str1.length;
//	System.out.println(str1.length);
	int n2=str2.length;
	
	if(n1!=n2)
	return false;
	Arrays.sort(str1);
	Arrays.sort(str2);
	for(int i=0;i<n1;i++) 
		if(str1[i]!=str2[i])
			return false;
		return true;

}
public static void main(String[]args) {
	char str1[]= {'t','e','s','t'};
	char str2[]= {'t','e','s','s'};
	if(areanagram(str1,str2))
		System.out.println("the two string anagram");
	else 
		System.out.println("two string are not angrma");
	}

}
