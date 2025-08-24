package this1;

public class thisa {
	int a=10;
	int num1=10;
	int num2=20;

thisa(int a,int b){
	this(10);
	
	System.out.println("address of constructor"+this);
}
thisa(int k){
//	this(12,12);
	System.out.println(this);
	System.out.println("hello");
}
void main() {
	int a=20;
	System.out.println("this is first line");
	System.out.println(this);
	System.out.println(a);
	System.out.println("golobal varaible"+this.a);
	
}
void sub() {
	this.main();
	int b=20;
	
	System.out.println("sub");
	System.out.println(b);
}

void add() {
	int n1=2;
	int n2=2;
	System.out.println("local varaible addition="+(n1+n2));
	System.out.println("global varaible addition="+(num1+num2));
	System.out.println(n1-n2);

	System.out.println(this);
	
}
}