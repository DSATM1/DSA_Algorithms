import java.sql.SQLOutput;

public class Chat_Examples
{
    public static void getSum()
    {
        int arr[] = {1, 2, 3, 4, 5};
        int sum = 0;
        for(int i = 0; i < arr.length; i++)
        {
            sum = sum + arr[i];
        }
        System.out.println(sum);
    }

    public static void countEven()
    {
        int arr[] = {10, 15, 20, 25, 30, 35};
        int countEven = 0;

        for(int i = 0; i < arr.length; i++)
        {
            if(arr[i] % 2 == 0)
            {
                countEven++;
            }
        }
        System.out.println(countEven);
    }

    public static void countOdd()
    {
        int arr[] = {10, 15, 20, 25, 30, 35};
        int countOdd = 0;
        for(int i = 0; i < arr.length; i++)
        {
            if(arr[i] % 2 != 0)
            {
                countOdd++;
            }
        }
        System.out.println(countOdd);
    }

    public static void maxAndMinElement()
    {
        int arr[] = {10, 125, 20, 0, 25, 30, 35};
        int max = arr[0];
        int min = arr[0];
        for(int i = 0; i < arr.length; i++)
        {
            if(arr[i] > max)
            {
                max = arr[i];
            }
            else if(arr[i] < min)
            {
                min = arr[i];
            }
        }
        System.out.println("Max : " + max);
        System.out.println("Min : " + min);
    }

    public static void getAvg()
    {
        int arr[] = {10, 15, 20, 25, 30, 35};
        double avg = 0;
        int sum = 0;
        for(int i = 0; i < arr.length; i++)
        {
            sum = sum+arr[i];
        }
        avg = sum / arr.length;
        System.out.println(avg);
    }

    // p2
    public static void getStausOfNumbers()
    {
        int arr[] = {10, -15, 20, 25, -30, 35,0,0};
        int countPos = 0;
        int countNeg = 0;
        int countZero = 0;

        for(int i = 0; i < arr.length; i++)
        {
            if( arr[i] > 0)
            {
                countPos++;
            }
            else if(arr[i] < 0)
            {
                countNeg++;
            }
            else
            {
                countZero++;
            }
        }

        System.out.println(countPos);
        System.out.println(countNeg);
        System.out.println(countZero);

    }

    public static void linearSearch()
    {
        int arr[] = {10, 15, 20, 25, 30, 35};
        int key = 320;
        boolean isKeyFound = false;

        for(int i = 0; i < arr.length; i++)
        {
            if(arr[i] == key)
            {
                isKeyFound = true;
            }
        }
        System.out.println(isKeyFound);
    }

    public static void revArray()
    {
        int arr[] = {10, 15, 20, 25, 30, 35};

        for(int i = arr.length - 1; i >= 0; i--)
        {
            System.out.print(arr[i] + " ");
        }
    }

    public static void isArraySorted()
    {
        int arr[] = {10, 15,0, 20, 25, 30, 35};
        boolean sortedArray = false;
        System.out.println();
        for(int i = 0; i< arr.length - 1; i++)
        {
            if(arr[i] < arr[i+1])
            {
                sortedArray = true;
            }
        }
        System.out.println(sortedArray);
    }

    static void main(String[] args)
    {
        getSum();
        countEven();
        countOdd();
        maxAndMinElement();
        getAvg();
        getStausOfNumbers();
        linearSearch();
        revArray();
        isArraySorted();
    }
}

// Level 2 – Basic logic building
//No.	Problem
//07	Count positive, negative and zero elements
//08	Search for an element (Linear Search)
//09	Reverse an array
//10	Check whether an array is sorted
//11	Find the second-largest element
//12	Count occurrences of a given element

// Level 3 – Foundation challenges
//No.	Problem
//13	Copy one array into another
//14	Find duplicate elements
//15	Move all zeros to the end
//16	Remove duplicates from a sorted array