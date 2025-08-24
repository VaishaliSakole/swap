package iterativestatement;

public class even_number {

 public static void main(String[] args) {
	 int sum=0;
    System.out.println("Even numbers between 1 and 100:");
    for (int i = 1; i <= 100; i++) {
        if (i % 2 == 0) {//if(i%2==1)->odd number
            System.out.println(i + " ");
        }
      
    }
    }
}

