package com.tka.july31;

public class test {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
//		String s1="vaishali";
		String s= new String("vaishali sakole");
		System.out.println("value for heap memory="+s);
		System.out.println("value for scp memory="+s.intern());
		
		
		//cheak the hashcode 
		String s2=new String("tka");
		String s3=s2;
		System.out.println(s2.hashCode());
		System.out.println(s3.hashCode());
		
		System.out.println(s2.equals(s3));
//		System.out.println(1);
		
		System.err.println("hii");
	}

}
//string method 
//stirng buuffer method 
//what is sting and sting buffer and string builder
//what is the contract operator ==