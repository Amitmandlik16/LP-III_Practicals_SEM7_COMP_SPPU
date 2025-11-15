/* 4. Write a program to solve a 0-1 Knapsack problem using 
dynamic programming or branch and bound strategy.*/

import java.util.*;

class Item
{
    int profit;
    int weight;
    Item(int profit,int weight)
    {
        this.profit=profit;
        this.weight=weight;
    }
    @Override
    public String toString()
    {
        return "Profit:"+profit+" Weight:"+weight;
    }
};
class ZeroOneKnapsack
{

    public static int solveZeroOneKnapsack(int n,int max,int weight[],int profit[])
    {
        Item[] items=new Item[n];
        for(int i=0;i<n;i++)
        {
            items[i]=new Item(profit[i],weight[i]);
        }

        Arrays.sort(items,(a,b)->Integer.compare(a.weight,b.weight));


        int[][] dp=new int[n+1][max+1];

        for(int i=1;i<=n;i++)
        {
            for(int w=1;w<=max;w++)
            {
                if(items[i-1].weight<=w)
                {
                    int includeItem=items[i-1].profit+dp[i-1][w-items[i-1].weight];
                    int excludeItem=dp[i-1][w];
                    dp[i][w]=Math.max(includeItem,excludeItem);
                }
                else
                {
                    dp[i][w]=dp[i-1][w];
                }
            }
        }

        return dp[n][max];        
    }

    public static void main(String [] args)
    {
        Scanner sc=new Scanner(System.in);

        System.out.println("Enter total no. of objects");
        int n=sc.nextInt();

        System.out.println("Enter Max Weight capacity");
        int maxcapacity=sc.nextInt();


        int weight[]=new int[n];
        int profit[]=new int[n];

        for(int i=0;i<n;i++)
        {
            System.out.println("Enter weight of object no. "+i);
            weight[i]=sc.nextInt();

            System.out.println("Enter profit of object no. "+i);
            profit[i]=sc.nextInt();
        }

        int maxprofit=solveZeroOneKnapsack(n,maxcapacity,weight,profit);

        System.out.println("Max Profit is "+maxprofit);

    }
}