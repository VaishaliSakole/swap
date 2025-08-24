package com.tka.aug19;

public class student {
private int roll;
private String name;
public student(int roll, String name) {
	super();
	this.roll = roll;
	this.name = name;
}
void display() {
	System.out.println(this.roll);
	System.out.println(this.name);
	
}
@Override
public void finalize() {
	System.out.println(this);
	System.out.println("this is akhiri echa wali method");
}
}
