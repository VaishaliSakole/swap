package simple;

public class count_degit {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		  int count = 0, num = 0063452;

		    while (num != 0) {
		       num = num/10;
		    count++;
		    }

		    System.out.println("Number of digits: " + count);
		  }
		}


