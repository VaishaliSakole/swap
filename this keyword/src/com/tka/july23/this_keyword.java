package com.tka.july23;

public class this_keyword {
        int p=10;
        String name;
        
        this_keyword(int p){
        	System.out.println(p);
        	System.out.println(this);
        }
        
        
        void m1()
        {int p=20;
        System.out.println(this);
        	System.out.println(p);
        	System.out.println(this.p);
        }
        void m2()
        {	int p=10;
        	System.out.println(p);
    	System.out.println(this.p);
        	this.m1();
        	System.out.println(this);
        }
}

 
 

