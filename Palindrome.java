package com.codegnan.controlstatements;

import java.util.Scanner;

public class Palindrome {

	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		System.out.println("Enter the number:  ");
		int num= scanner.nextInt();
		int result=num;
		int answer = 0;
		while(num > 0) {
			int lastdigit=num%10;
			answer=answer* 10+lastdigit;
			num=num/10;
		}
		if(result==answer) {
			System.out.println("palindrome");
		}else {
			System.out.println(" not palindrome");
	}
	}
}