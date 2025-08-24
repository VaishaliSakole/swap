package this1;

public class test_this {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		thisa a=new thisa(12,12);
		System.out.println("address of outside const"+a);
		
		thisa b=new thisa(10);
		
thisa t=new thisa(12,23);
System.out.println(t);
t.main();

thisa t1=new thisa(23,23);
System.out.println("sub class"+t1);
t1.sub();


thisa t2=new thisa(10);
System.out.println("second constur"+t2);
System.out.println("****************************************");
 
t2.add();
System.out.println(t2);
	}

}
