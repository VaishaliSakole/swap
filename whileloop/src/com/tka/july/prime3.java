package com.tka.july;

public class prime3 {
	public static void main(String[] args) {
int num = 32, i = 2;
boolean number = false;
if (num == 0 || num == 1) {
    number = true;
}

while (i <= num / 2) {
  if (num % i == 0) {
    number = true;
    break;
  }
  i++;
}

if (!number)
  System.out.println(num + " is a prime number.");
else
  System.out.println(num + " is not a prime number.");
}
}
