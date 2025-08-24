package com.tka.july24;

public class child extends parent{
	int p=30;
	
	child () {
		super();
		System.out.println("child constructor");
	}
	child(int a){
		super();
		System.out.println("sper method");
		
	}

	void byke1() {
		System.out.println("byke");
	}
	
	void property() {
		int p=40;
		System.out.println("child="+p);
		System.out.println("local varaible="+this.p);
		System.out.println("parent varaible="+super.p);

		
		
	}

}
