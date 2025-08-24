package important_question_on_multithreading;

public class even_thread extends Thread {
	public void run() {
		for(int i=0;i<=10;i=i+2) {
			System.out.println("even"+i);
			
			
		
		}
	}

}
