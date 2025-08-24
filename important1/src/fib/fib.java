package fib;

public class fib {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int n=10;
int a=1;
int b=0;
for(int i= 0;i<n;i++) {
	int c=a+b;
	a=b;
	b=c;
	System.out.println(a);
	
}
	}

}
