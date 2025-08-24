package com.tka.aug23;

public class test {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		//function interface
		myinterface obj=new myinterface() {
			@Override
			public int compute(int n1,int n2) {
				return n1+n2;
			
			}};
		System.out.println(obj.compute(10, 20));
		
		
		myinterface obj2=new myinterface() {
			@Override
			public int compute(int n1,int n2) {
				return n1*n2;
			
			}};
		System.out.println(obj2.compute(10, 20));

		
		
		
		//lambada
		myinterface obj4=(int n1,int n2)->n1+n2;
		System.out.println(obj4.compute(12,10));
		myinterface obj8=(int n1,int n2)->n1-n2;
		System.out.println(obj8.compute(30, 10));
		
		
	myinterface obj5=(int a,int b)->a+b;
	myinterface obj6=(a,b)->{if(a>b)return a*a;else return b*b;};
	System.out.println(obj6.compute(15, 25));
	System.out.println(obj2.compute(12, 10));
	System.out.println(obj.compute(10, 30));
	}


}

