package com.tka.aug24;

public class test {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		interface_example ac=new interface_example() {
		@Override
		public int arithmaticoperation(int a,int b) {
			return a+b;
		}};
		System.out.println("addition: "+ac.arithmaticoperation(1,20));
		
		interface_example ac1=new interface_example() {
		@Override
		public int arithmaticoperation(int a,int b) {
			return a-b;
			
		}};
		System.out.println("substraction: "+ac1.arithmaticoperation(20, 100));
		
		
		interface_example ac2=new interface_example() {
		
			@Override
			public int arithmaticoperation(int a,int b) {
				return a*b;
			}};
			System.out.println("multiplication: "+ac2.arithmaticoperation(2,3));
			
		interface_example ac3=new interface_example() {
			@Override
			public int arithmaticoperation(int a,int b) {
				return a/b;
			
			}};
			System.out.println("division: "+ac3.arithmaticoperation(10, 2));
		}
	}


