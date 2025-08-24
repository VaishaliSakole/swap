package important_question_on_multithreading;

public class test_even_odd {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("main method");
//even_thread et=new even_thread();
//et.start();
//odd_thread ot=new odd_thread();
//ot.start();
new even_thread().start();
new odd_thread().start();
	}

}
