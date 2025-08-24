package overriding;

public class b extends a {
	void m3() {
		System.out.println(333);
	}
@Override
 void m2() {
	System.out.println(4444);
}
}
