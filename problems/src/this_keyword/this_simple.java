package this_keyword;

public class this_simple {
	int k=13;
	this_simple(int a,int b){
		this();
		System.out.println(a+b);
		System.out.println(this);
	
	
	}
	this_simple(){
		System.out.println("d");
	}
	
	void add() {
		
		System.out.println("addition");
           sub();
		
	}
	void sub() {
		int m=8;
		System.out.println("substraction");
		System.out.println(this);
		System.out.println(m);
	
		
	}
	
}
