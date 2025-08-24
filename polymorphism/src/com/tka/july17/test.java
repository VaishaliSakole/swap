package com.tka.july17;

public class test {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
calculator c=new calculator();

calculator c1=new calculator();
calculator c2=new calculator(12,"casio");

int a=c.add(12,12);
int b=c.add(01,10,10);
//float k=c.add(12.1,1.8,1.0,1.4);
double e=c.add(12, 12);
System.out.println(a);
System.out.println(b);
//System.out.println(k);
	}

}
