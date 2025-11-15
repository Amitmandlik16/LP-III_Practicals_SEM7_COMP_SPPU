/* 1. Write a program non-recursive and recursive program to calculate Fibonacci numbers and 
analyze their time and space complexity. */

import java.util.Scanner;

public class FibonacciSeries {
    public static void main(String[] args) {
        int n1 = 0, n2 = 1, n3, i, number;

       Scanner input = new Scanner(System.in);
        System.out.print("Enter the number of elements: ");

        number = input.nextInt();

        System.out.print(n1 + " " + n2 + " ");

        for (i = 2; i < number; ++i) {
            n3 = n1 + n2;
            System.out.print(n3 + " ");
            n1 = n2;
            n2 = n3;
        }
        
        input.close();
    }
}