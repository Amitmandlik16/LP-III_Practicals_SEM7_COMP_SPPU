/* 3. Write a program to solve a fractional Knapsack problem using a greedy method. */

import java.util.Arrays;
import java.util.Scanner;

class Item implements Comparable<Item> {
    double value;
    double weight;
    double ratio;

    public Item(double value, double weight) {
        this.value = value;
        this.weight = weight;
        this.ratio = value / weight;
    }

    @Override
    public int compareTo(Item other) {
        return Double.compare(other.ratio, this.ratio);
    }
}

public class FractionalKnapsack {

    public static double solve(int n, double capacity, Item[] items) {
        Arrays.sort(items);

        double totalValue = 0.0;

        for (Item item : items) {
            if (item.weight <= capacity) {
                capacity -= item.weight;
                totalValue += item.value;
            } else {
                totalValue += item.value * (capacity / item.weight);
                break;
            }
        }

        return totalValue;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter number of items: ");
        int n = scanner.nextInt();
        Item[] items = new Item[n];

        System.out.println("Enter value and weight of each item:");
        for (int i = 0; i < n; i++) {
            double value = scanner.nextDouble();
            double weight = scanner.nextDouble();
            items[i] = new Item(value, weight);
        }

        System.out.print("Enter capacity of knapsack: ");
        double capacity = scanner.nextDouble();

        double maxValue = solve(n, capacity, items);
        System.out.println("Maximum value in the knapsack = " + maxValue);

        scanner.close();
    }
}