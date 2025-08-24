package this_keyword;

public class thisk {
	int a=10;
	String name="vaishali";
thisk(int b){
     
		System.out.println(this);
	}
	

	
	void a() {
		System.out.println("a method name");
		System.out.println(this);
		
		
	}
	void b() {
		this.a();
		System.out.println("second method");
		System.out.println("b is method name");
		System.out.println(this);
	}
}
