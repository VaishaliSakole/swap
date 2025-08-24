package com.tka.july;
import java.util.*;
public class prime4 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
    int n=5;
   boolean r=true;
    if(n<=1) {
    	r=false;
    }
    
 
  for(int i=2;i<=Math.sqrt(n);i++){ // the condition can also be i<n//i<n/2
        if(n%i==0) {
        	r=false;
        	break;
        }
    
  }
    
	
  if(r) {
    	System.out.println("prime");
    }
    else {
    	System.out.println("not prime");
    }
	}
}


