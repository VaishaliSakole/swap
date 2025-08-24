package runablemultithreading;

public class test {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
SBI sb=new SBI();
sb.setName("amazong");
sb.start();

SBI sb1=new SBI();
sb1.setName("amazong");
sb1.start();

	}

}
