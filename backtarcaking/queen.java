import java.util.*;
public class queen {
    public static boolean issafe(String board[][],int row,int col)
    { //vertically upward
        for(int i=row-1;i>=0;i--)
        {
            if(board[i][col].equals("q"))
            {
                return false;
            }
        }
        //vertically left
        for(int i=row-1,j=col+1;i>=0&&j<board.length;i--,j++)
        {
            if(board[i][j].equals("q"))
            {
                return false;
            }
        }
        //vertically right
       for(int i=row-1,j=col-1;i>=0&&j>=0;i--,j--)
       {
        if(board[i][j].equals("q"))
        {
            return false;
        }
       }
        return true;
    }
    public static void nqueen(String board[][],int row)
    {   if(row==board.length)
        {
            print(board);
            return;
        }
        for(int i=0;i<board.length;i++)
        {
           if( issafe(board, row, i))
            {
                board[row][i]="q";
                nqueen(board, row+1);//recursive call
                board[row][i]="x";//backtrakcing
            }
        }
    }
    public static void print (String board[][])
    {
        for(int i=0;i<board.length;i++)
        {
            for(int j=0;j<board[i].length;j++)
            {
                System.out.print(board[i][j]+" ");
            }
            System.out.println();
        }
        System.out.println("___________chess__________");
    }
    public static void main(String[] args) {
       Scanner sc=new Scanner(System.in);
       System.out.print("enter the size of the board = ");
       int n=sc.nextInt();
        String board[][]=new String [n][n];
        for(int i=0;i<n;i++)
        {
            for(int j=0;j<n;j++)
            {
                board[i][j]="x";
            }
        }
        nqueen(board,0);
    }
}
