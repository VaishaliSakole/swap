package non_static_call_static;

public class non {
    
	
	void add(int a, int b) {
		System.out.println(a+b);
		sub(40,20);
	}
	

   static  void sub(int a,int b) {
	System.out.println(a-b);
}
}