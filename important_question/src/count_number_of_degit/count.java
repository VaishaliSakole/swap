package count_number_of_degit;

public class count {
	void counts() {

    int count = 0;
    	int num = 00034520312;

    while (num!=0) {
    num=num/10;
    count ++;
    }

    System.out.println("Number of digits: " + count);
  }
}
