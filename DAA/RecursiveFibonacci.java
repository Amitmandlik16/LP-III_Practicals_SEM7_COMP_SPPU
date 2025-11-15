/* 1. Write a program non-recursive and recursive program to calculate Fibonacci numbers and 
analyze their time and space complexity. */

import java.util.Scanner;

public class RecursiveFibonacci {

    private static int n1 = 0, n2 = 1, n3;

    public static void printFibonacci(int count) {
        if (count > 0) {
            n3 = n1 + n2;
            n1 = n2;
            n2 = n3;
            System.out.print(n3 + " ");
            printFibonacci(count - 1);
        }
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter the number of elements: ");
        int n = input.nextInt();

        System.out.print("Fibonacci Series: 0 1 ");

        long startTime = System.nanoTime();

        if (n > 2) {
            printFibonacci(n - 2);
        }

        long endTime = System.nanoTime();
        long durationInMicroseconds = (endTime - startTime) / 1000;

        System.out.println("\nElapsed Time: " + durationInMicroseconds + " microseconds");

        long estimatedSpace = 4L * 3 * (n > 2 ? n - 2 : 0);
        System.out.println("Estimated Space Used: " + estimatedSpace + " bytes");

        input.close();
    }
}