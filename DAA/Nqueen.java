/* 5.  Design n-Queens matrix having first Queen placed. Use backtracking to place remaining 
Queens to generate the final n-queen‘s matrix. */

import java.util.*;

class Nqueen
{

    public static void printBoard(int board[][],int n)
    {
        for(int i=0;i<n;i++)
        {
            for(int j=0;j<n;j++)
            {
                System.out.print(board[i][j]+" ");
            }
            System.out.println();
        }
    }


    public static boolean isSafe(int board[][],int n,int row,int col)
    {
        for(int j=0;j<col;j++)
        {
            if(board[row][j]==1)
            {
                return false;
            }
        }

        for(int i=0;i<row;i++)
        {
            if(board[i][col]==1)
            {
                return false;
            }
        }

        for(int i=row-1,j=col-1;i>=0 && j>=0;i--,j--)
        {
            if(board[i][j]==1)
            {
                return false;
            }
        }

        for(int i=row+1,j=col-1;i<n && j>=0;i++,j--)
        {
            if(board[i][j]==1)
            {
                return false;
            }
        }

        return true;
    }

    public static boolean solve(int board[][],int col,int n)
    {
        if(col>=n)
        {
            return true;
        }

        for(int row=0;row<n;row++)
        {
            if(isSafe(board,n,row,col))
            {
                board[row][col]=1;

                if(solve(board,col+1,n))
                {
                    return true;
                }
                board[row][col]=0;
            }
        }
        return false;
    }


    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);

        int n;

        System.out.println("Enter the size of the board N*N");
        n=sc.nextInt();

        int board[][]=new int[n][n];

        int frow,fcol;

        System.out.println("Position of First Queen to be placed");
        System.out.print("Row:");
        frow=sc.nextInt();

        System.out.print("Column");
        fcol=sc.nextInt();

        if((frow<0 || frow>n-1) || (fcol<0 || fcol>n-1))
        {
            System.out.println("You have given invalid position of first queen to be placed");
            return;
        }

        board[frow][fcol]=1;

        if(solve(board,fcol+1,n))
        {
            printBoard(board,n);
        }
        else
        {
            System.out.println("No solution found");
        }

    }
}