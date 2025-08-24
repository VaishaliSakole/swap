package multilavel;

public class grandmother_test {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
grandmother gm=new mother();
gm.gold();


	
	mother m=new  daugheter();
	m.cash();
	m.gold();
	m.gold();
	System.out.println("simple constructor");
	
	grandmother g=new grandmother();
	g.gold();
	mother m1=new mother();
	m1.gold();
	m1.cash();
	m1.gold();
	
	daugheter d1=new daugheter();
	d1.gold();
	d1.cash();
	d1.gold();
	d1.car();
	
	

}
}