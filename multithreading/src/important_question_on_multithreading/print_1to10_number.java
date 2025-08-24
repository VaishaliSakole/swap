package important_question_on_multithreading;

public class print_1to10_number  extends Thread{
 public void run() {
	 for(int i=1;i<=10;i++) {
	  System.out.println(i);
	 }
  }
}
