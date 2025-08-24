package single_inheritance;

public class test_parent_child {

	public static void main(String[] args) {

		// TODO Auto-generated method stub
System.out.println("dispach");
		parent p=new child();
p.property();


	System.out.println("simple object");
	child c=new child();
	c.property();
	c.property1();

}
}