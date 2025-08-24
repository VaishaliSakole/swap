package factorial;

public class fact {

	public static void main(String[] args) {

	
    int num = 6,
    i = 1;
    long factorial = 1;
    while(i <= num)
    {
    	System.out.println(i);
        factorial=factorial*i;
        i++;
    }
    System.out.printf("Factorial of %d = %d", num, factorial);
}

}
