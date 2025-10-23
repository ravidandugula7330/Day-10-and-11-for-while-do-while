package com.codegnan.controlstatements;

import java.util.Scanner;

public class Sumof_all_prime_numbers {

	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int n= scanner.nextInt();

        int sum = 0;  // to store sum of prime numbers

        // outer loop: check every number from 2 to n
        for (int i = 2; i <= n; i++) {
            boolean isPrime = true;

            // inner loop: check if i is prime
            for (int j = 2; j <= i / 2; j++) {
                if (i % j == 0) {
                    isPrime = false; // not prime
                    break;
                }
            }

            // if i is prime, add to sum
            if (isPrime) {
                sum += i;
            }
        }

        System.out.println("Sum of prime numbers up to " + n + " = " + sum);

	}

}