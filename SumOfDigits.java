package com.codegnan.controlstatements;

import java.util.Scanner;

public class SumOfDigits {

	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		System.out.println("Enter a number");
		int n = scanner.nextInt();
		
		int sum = 0;//to count digits
		
		
		
		while (n>0) {
			int digit = n%10;//extract last digit
			sum = sum + digit;//add sum
			n=n/10;//to remove last digit
			scanner.close();
		}
		System.out.println("sum of digits :" + sum);
	}

}
