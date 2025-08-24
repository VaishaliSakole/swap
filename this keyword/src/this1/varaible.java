package this1;

public class varaible {
	
	void var() {
//varaible golbal 
	int a=10;
	int b=20;
	System.out.println(a);
	System.out.println(this);

	
	}
	//void method 
	void main() {
		int k=40;
		System.out.println(k);
		
		
		
	}
	
		void sub() {
			System.out.println(this);
		}
	//constructor 
	varaible() {
		this(2,2);
		System.out.println(this);
		System.out.println("*"+this);
		
	}
	varaible(int k,int l){
		System.out.println(k);
		System.out.print(this);
	}
}
