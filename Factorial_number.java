package com.codegnan.controlstatements;

import java.util.Scanner;

public class Factorial_number {

	public static void main(String[] args) {
		int i , num , fact=1;
		Scanner scanner = new Scanner(System.in);
		System.out.println("Enter the number:  ");
		num= scanner.nextInt();
		
		for(i=1;i<=num;i++) {
			fact=fact*i;
			
		}
		System.out.println("facoriarl of "+ num + "is:"+ fact);
	}

}