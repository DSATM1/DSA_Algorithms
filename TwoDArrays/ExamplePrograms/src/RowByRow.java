public class RowByRow
{
    static void printArray(int a1[][])
    {
        for(int row = 0; row < a1.length; row++)
        {
            for(int col = 0; col < a1[row].length; col++)
            {
                System.out.print(a1[row][col] + " ");
            }
            System.out.println();
        }
    }

    static void printTwoDArray(int A[][])
    {
        System.out.println("2D Matrix : ");
        for(int row = 0; row < A.length; row++)
        {
            for(int col = 0; col < A[row].length; col++)
            {
                System.out.print(A[row][col] + " ");
            }
            System.out.println();
        }
    }

    static void particularRow(int A[][], int rowNumber)
    {
        System.out.println("Particular Row : ");
        if(A == null)
        {
            return;
        }
        if(rowNumber <= 0 || rowNumber > A.length - 1)
        {
            return;
        }
        for(int col = 0; col < A[rowNumber - 1].length; col++)
        {
            System.out.print(A[rowNumber - 1][col] + " ");
        }
        System.out.println();
    }

    static void particularColumn(int A[][], int colNumber)
    {
        System.out.println("Particular Column :");
        if(A == null)
        {
            return;
        }
        if(colNumber <= 0 || colNumber > A.length - 1)
        {
            return;
        }

        for(int row = 0 ; row < A[colNumber - 1].length; row++)
        {
            if(colNumber > A[row].length)
            {
                System.out.println("No data in this column");
                continue;
            }
            System.out.println(A[row][colNumber - 1] + " ");
        }
        System.out.println();
    }

    // WAF to print value in the last column of every row in a jagged array
    static void lastDataofJaggedArray(int arr[][])
    {
        System.out.println("Last Column Data in Jagged Array : ");
        for(int row = 0; row < arr.length; row++)
        {
            int lastIndex = arr[row].length - 1;
            if(arr[row].length > 0)
            {
                System.out.println(arr[row][lastIndex]);
            }
        }
        System.out.println();
    }

    static void printDiagonal(int A[][])
    {
        System.out.println("Diagonal From Left Top - Right Bottom : ");
        for(int row = 0; row < A.length; row++)
        {
            for(int col = 0; col < A[row].length; col++)
            {
                if(row == col)
                {
                   System.out.print(A[row][col] + "   ");
                }
                else
                {
                   System.out.print("   ");
                }
            }
            System.out.println();
        }
        System.out.println();
    }

    static void printrightDiagonal(int A[][])
    {
        System.out.println("Diagonal From Right Top - Left Bottom : ");
        for(int row = 0; row < A.length; row++)
        {
            for(int col = 0; col < A[row].length; col++)
            {
                if(row+col == A.length - 1)
                {
                    System.out.print(A[row][col] + " ");
                }
                else
                {
                    System.out.print("   ");
                }
            }
            System.out.println();
        }
        System.out.println();
    }

    static void printBothDiagonals(int A[][])
    {
        System.out.println("Diagonal X formation : ");
        for(int row = 0; row < A.length;row++)
        {
            for(int col = 0; col < A[row].length; col++)
            {
                if(row + col == A.length - 1)
                {
                    System.out.print(A[row][col] + " ");
                }
                else if (row == col)
                {
                    System.out.print(A[row][col] + " ");
                }
                else
                {
                    System.out.print("   ");
                }
            }
            System.out.println("   ");
        }
        System.out.println();
    }

    public static void main(String[] args)
    {

        // WAF to print 3X3 2D int array
        int a1[][] = {{1,2,3},{4,5,6},{7,8,9}};
        // printArray(a1);

        // Jagged Array
        int [][]A = new int[5][];

        A[0] = new int[]{11,12,13,14,15};
        A[1] = new int[]{21,22,23,24,25};
        A[2] = new int[]{31,32,33,34,35};
        A[3] = new int[]{41,42,43,44,45};
        A[4] = new int[]{51,52,53,54,55};

        printTwoDArray(A);
        System.out.println();
        particularRow(A,1);
        System.out.println();
        particularColumn(A,4);
        System.out.println();
        printDiagonal(A);
        System.out.println();
        printrightDiagonal(A);
        System.out.println();
        printBothDiagonals(A);
        System.out.println();
        lastDataofJaggedArray(A);
    }
}






