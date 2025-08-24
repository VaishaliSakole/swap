package com.tka.aug1;

public class testvowels {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String k="vaishali";
int count=vowels.countvowels(k);
System.out.println("total number of vowels="+count);
	

String[]name= {"om","vaishnavi","akshara","adarsh","samarth"};
vowels.countvowelsarray(name);

String s="vaishali";
//vowels.rev(s);

	String na="madam";
    
	
	String originalStr = "Hello";
	String reversedStr = "";
	String dup="olleH";
	{
	for (int i = 0; i < originalStr.length(); i++) {
	  reversedStr = originalStr.charAt(i) + reversedStr;
	}

	System.out.println("Reversed string: "+ reversedStr);
}
	
	if(originalStr==reversedStr) {
		System.out.println("String is equal");
		
	}
	}
}

	


