package reverse_number;

public class reverse_number {
	void reverse (int num) {
 int  reversed = 0;
 
 System.out.println("Original Number: " + num);


 while(num != 0) {
   int digit = num % 10;
   reversed = reversed * 10 + digit;

//     num /= 10;
     num=num/10;
 }

 System.out.println("Reversed Number: " + reversed);
}
}