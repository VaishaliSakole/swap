package iterativestatement;

public class countthedigit {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
	     int number = 12345;
int count = 0;

while (number != 0) {
    number = number / 10;
    count++;
}

System.out.println("Number of digits: " + count);
}
}


