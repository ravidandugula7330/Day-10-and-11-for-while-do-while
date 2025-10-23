package com.codegnan.controlstatements;

import java.util.Scanner;

public class Even_and_odd_sum {

	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		System.out.println("Enter the number:  ");
		int num= scanner.nextInt();
		
		int evensum=0;
		int oddsum=0;
		
		for (int i=0;i<num;i++) {
			if(i%2==0) {
				evensum+=i;
			}else {
				oddsum+=i;
			}
		}
		System.out.println("sum of even numbers :"+evensum);
		System.out.println("sum of odd numbers :"+oddsum);
	}

}