public class Patterns
{
    static void solidSquarePattern()
    {
        int n = 4;

        // for each row - n columns
        for(int row = 1; row <= n; row++)
        {
            for(int col = 1; col <= n; col++)
            {
                // print *
                System.out.print("* ");
            }
            // move to next line or row
            System.out.println();
        }
        System.out.println();
    }

    static void pattern1()
    {
        int n = 3;

        for(int row = 0; row < n; row++)
        {
            for(int col = 0; col < n + 2; col++)
            {
                System.out.print("* ");
            }
            System.out.println();
        }
        System.out.println();
    }

    static void rightAngle()
    {
        int n = 5;

        for(int row = 0; row < n; row++)
        {
            for(int col = 0; col <= row; col++)
            {
                System.out.print("* ");
            }
            System.out.println();
        }
        System.out.println();

    }

    static void solidRombus()
    {
        int n = 5;
        for(int row = 0; row < n; row++)
        {
            for(int space = 0; space < n - row; space++)
            {
                System.out.print("  ");
            }
            for(int star = 0; star < n; star++)
            {
                System.out.print("* ");
            }
            System.out.println();
        }
        System.out.println();
    }

    static void invertedStarPt()
    {
       int n = 5;
       for(int row = 0; row < n; row++)
       {
           for(int col = 0; col < n - row; col++)
           {
               System.out.print("* ");
           }
           System.out.println();
       }
        System.out.println();
    }

    static void main(String[] args)
    {
        System.out.println("1 --> Pattern 4X4");
        solidSquarePattern();
        System.out.println("2 --> Pattern 3X5");
        pattern1();
        System.out.println("3 --> Right Angle ");
        rightAngle();
        System.out.println("4 --> Solid Rombus Pattern");
        solidRombus();
        System.out.println("5 --> Inverted Star Pattern ");
        invertedStarPt();
        System.out.println("6 --> ");
        System.out.println("7 --> ");
        System.out.println("8 --> ");
        System.out.println("9 --> ");
        System.out.println("10 --> ");
        System.out.println("11 --> ");
        System.out.println("12 --> ");
        System.out.println("13 --> ");
        System.out.println("14 --> ");
        System.out.println("15 --> ");
        System.out.println("16 --> ");
        System.out.println("17 --> ");
        System.out.println("18 --> ");
        System.out.println("19 --> ");
        System.out.println("20 --> ");
        System.out.println("21 --> ");
    }
}