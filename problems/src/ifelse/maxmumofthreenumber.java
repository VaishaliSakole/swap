package ifelse;

public class maxmumofthreenumber {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
	int a=10;
	int b=20;
	int c=20;
	if(a>b&&a>c) {
		System.out.println("a is greater");
		
	}
	else if(b>a&&b>c){
		System.out.println("b is greater");
	}
	else if(a==b||a==c||b==c) {
		System.out.println(" two number is equal");
	}
	else {
		System.out.println("c is greater");
	}
	}

}
