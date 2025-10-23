package com.codegnan.controlstatements;

import java.util.Scanner;

public class ArmstrongNumber {

	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		System.out.println("Enter the number:  ");
		int num= scanner.nextInt();
		
		int original =num;
		int sum=0;
		
		while(num>0) {
			int lastdigit = num%10;
			sum= sum+(lastdigit*lastdigit*lastdigit);
			num=num/10;
			
		}

		if(sum==original) {
			System.out.println("entered number  "+original+"  is armstrong number");
		}else {
			System.out.println("entered number  "+original+"  is  not a armstrong number");
		}
	}

}
