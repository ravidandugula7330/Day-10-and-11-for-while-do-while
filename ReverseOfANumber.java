package com.codegnan.controlstatements;

import java.util.Scanner;

public class ReverseOfANumber {

	public static void main(String[] args) {

		Scanner scanner = new Scanner(System.in);
		System.out.println("Enter a number");
		int n = scanner.nextInt();
		
		int rev=0;
		
		
		while(n!=0) {
			int digit=n%10;
			rev=(rev*10)+digit;
			n=n/10;
			
		}
		System.out.println("Reversed number :" +rev);
	}

}
