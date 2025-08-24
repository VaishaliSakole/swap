package access_specifier;

public class access {
public int a=10;
private int b=20;
protected int c=30;
int d=40;



 public void add(int a) {
	System.out.println("public="+a);
	System.out.println(b);
	System.out.println(c);
	System.out.println(d);
	sub(7);
 }

 private void sub(int b) {
	 System.out.println("private="+a);
		System.out.println(b);
		System.out.println(c);
		System.out.println(d);
	 
	 
 }
 protected void multi(int c) {
 System.out.println("protected="+a);
	System.out.println(b);
	System.out.println(c);
	System.out.println(d);
}
}
