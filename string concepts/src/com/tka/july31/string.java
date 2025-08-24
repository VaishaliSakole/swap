package com.tka.july31;

public class string {
	String name="vaishali";
	String last="sakole";
	String unick="";
	public static void main(String[]args) {
		
		String s=new String("welcome");
	System.out.println("value of heap memory="+s);
	System.out.println("value of scp memory="+s.intern());
	
	String s2=new String("tka");
	String s3=s2;
	System.out.println(s2.hashCode());
	System.out.println(s3.hashCode());
	
	System.out.println(s2.equals(s3));
	 String name="vaishali";
	 String last="sakole";
	System.out.println(name.equals(last));
	
//method of sting in java

char n=name.charAt(0);//print the single character in the list
System.out.println(n);


int result = name.codePointAt(1);//print unicode value
System.out.println(result);

System.out.println(name.concat(last));//print name and last name;

System.out.println(name.endsWith("i"));//print the last degit then  print ture;
System.out.println(name.endsWith("v"));//print false;

System.out.println(name.contains("vai"));//print sequancelly sting true;
System.out.println(name.contains("vi"));//print randrom character then false;

System.out.println(name.indexOf("v"));//cheak the index of value

//System.out.println(unick.isEmpty());//

String fruits = String.join(" ", "Orange", "Apple", "Mango");
System.out.println(fruits);//The join() method joins one or more strings with a specified separator;


String myStr = "Hello planet earth, you are a great planet.";//The lastIndexOf() method returns the position of the last occurrence of specified character
System.out.println(myStr.lastIndexOf("planet"));

System.out.println(name.length());//print the lenght of character


System.out.println(name.replace('i', 'k'));//replace the values of 

String my = "I love cats. Cats are very easy to love. Cats are very popular.";
String regex = "(?i)cat";
System.out.println(myStr.replaceAll(regex, "dog"));


char[] myArray = {'a', 'b', 'c'};
System.out.println(String.valueOf(myArray));
System.out.println(String.valueOf('A'));


String m = "       Hello World!       ";//remove the extra space
System.out.println(m.trim());

String txt = "Hello World";
System.out.println(txt.toUpperCase());
System.out.println(txt.toLowerCase());

String myStr1 = "Hello, World!";
System.out.println(myStr1.toString());

String myStr2 = "Hello";
char[] myArray1 = myStr2.toCharArray();
System.out.println(myArray1[0]);

String myStr3 = "Hello, World!";//print the range of that number values
System.out.println(myStr3.substring(7, 9));

String myStr6 = "Hello %s! One kilobyte is %,d bytes.";
String result1 = String.format(myStr6, "World", 1024);
System.out.println(result1);
}
}