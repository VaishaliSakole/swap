package com.tka.aug1;

public class vowels {
 private vowels() {}

public static int countvowels(String s) {
	int count=0;
	for(int i=0;i<s.length();i++) {
		char ch=s.charAt(i);
		if(ch=='a'||ch=='e'||ch=='i'||ch=='o'||ch=='u'||ch=='A'||ch=='E'||ch=='I'||ch=='O'||ch=='U') {
		
		count++;
System.out.println(ch);

	}
	
}
	return count;
}
static void countvowelsarray(String[] name) {
	// TODO Auto-generated method stub
	for(String n:name) {
		int count=0;
		count=countvowels(n);
		System.out.println(count);
	}
	for(String n:name) {
		
		System.out.println(n.toUpperCase()+"---------->"+n.length());
//		System.out.println(n.length());
		
	}
	StringBuffer sb=new StringBuffer();
	
	for(int i=sb.length()-1;i>=0;i++) {
		sb.append(sb.charAt(i));
	}
//		
//		
	
	

	}
}

