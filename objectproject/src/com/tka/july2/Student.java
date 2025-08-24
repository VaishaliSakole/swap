package com.tka.july2;

public class Student {
  public void m1() {
	System.out.println("start of m1 method");
	System.out.println(111);
	Student s1=new Student();
	System.out.println(s1);
	s1.m2();
	System.out.println("end of m1 method");
  }
  void m2() {
	  System.out.println("start of m2 method");
		System.out.println(222);
		
		
		System.out.println("end of m2 method");
	  
	}
  }

