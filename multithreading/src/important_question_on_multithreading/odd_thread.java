package important_question_on_multithreading;

public class odd_thread extends Thread {
	public void run() {
		
		
		for(int j=1;j<=10;j=j+2) {
		System.out.println("odd"+j);
	}

}}
