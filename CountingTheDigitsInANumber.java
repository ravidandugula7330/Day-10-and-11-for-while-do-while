package com.codegnan.controlstatements;

import java.util.Scanner;

public class CountingTheDigitsInANumber {

	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		System.out.println("Enter a number");
		int n = scanner.nextInt();
		
	 int count = 0;//for counting number
	
	 if(n<0) {
		 n=-n;
	 }
	 if(n==0) {
		 count=1;
	 }else {
		 while(n>0) {
			 n=n/10;
			 count++;
		 }
		 
	 }
	System.out.println("Number of digits: " +count);
	}
	

}
