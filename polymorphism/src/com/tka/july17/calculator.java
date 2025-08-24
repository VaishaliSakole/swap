package com.tka.july17;

public class calculator {
int price;
String name;
 calculator(){
	 System.out.println("zero parameter ");
 }
 calculator(int p,String cname){
	 System.out.println("two parameter");
	 price =p;
	name=cname;
	 
 }
	
public	int add(int a,int b) {
	
		return a+b;
	}
	int add(int a,int b,int c) {
	return a+b+c;
	
	
	}
//	 float add(float a,float b,float c,float d) {
//		return a+b+c+d;
//	}
	double add(double a,double b) {
	return a+b;
	}
}
