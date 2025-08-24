package hirarchical;

public class test {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
parent1 p=new child1();
p.car();
	
	child1 c1=new child1();
	c1.car();
	c1.byke();
	child2 c2=new child2();
	c2.car();
	c2.home();
	c2.car();
	
System.out.println("simple constructor");
parent1 p1=new parent1();
p1.car();


child1 c=new child1();
c.car();
c.byke();

child2 cn=new child2();
cn.car();
cn.home();
cn.car();



}
}
