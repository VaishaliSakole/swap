package sum1;

public class sumof5 {
void total(int num) {

int sum=0;

while(num !=0) {

int num1=num%10;
  sum+=num1;
 num=num/10;
}

System.out.println(sum);

	}
}
