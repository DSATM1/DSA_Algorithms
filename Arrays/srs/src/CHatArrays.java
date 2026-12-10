public class CHatArrays
{
    // Print all elements of an array.
    public static void printArray()
    {
        int arr[] = {10, 20, 30, 40, 50};
        System.out.print("Array : " );
        for(int i = 0; i < arr.length; i++)
        {
            System.out.print(arr[i] + " ");
        }
        System.out.println();
    }

    // Find the sum of all elements.
    public static void sumOfArray()
    {
        int arr[] = {10, 20, 30, 40, 50};
        int sum = 0;
        System.out.print("Sum of Array : ");
        for(int i = 0; i < arr.length; i++)
        {
            sum += arr[i];
        }
        System.out.print(sum);
        System.out.println();
    }

    // Find the average of array elements.
    public static void averageOfArray()
    {
        int arr[] = {10, 20, 30, 40, 50};
        double avg = 0;
        int sum = 0;
        System.out.print("Average of Array Elements : ");
        for(int i = 0; i < arr.length; i++)
        {
            sum += arr[i];
        }
        avg = sum / arr.length;
        System.out.print(avg);
        System.out.println();
    }

    // Find the largest element.
    public static void largestElementInArray()
    {
        int arr[] = {10, 20, 30, 40, 50};
        int largest = arr[0];
        System.out.print("Largest Element in Array is : " );
        for(int i = 0; i < arr.length; i++)
        {
            if(arr[i] > largest)
            {
                largest = arr[i];
            }
        }
        System.out.print(largest);
        System.out.println();
    }

    // Find the smallest element.
    public static void smallestElementInArray()
    {
        int arr[] = {10, 20, 30, 40, 50};
        int smallest = arr[0];
        System.out.print("Smallest Element in Array is : ");
        for(int i = 0; i < arr.length; i++)
        {
            if(arr[i] < smallest)
            {
                smallest = arr[i];
            }
        }
        System.out.println(smallest);
    }

    // Count even and odd elements.
    public static void countEvenOdd()
    {
        int arr[] = {1,2,3,4,5,6,7,8,9};
        int countEven = 0;
        int countOdd = 0;
        for(int i = 0 ; i <arr.length; i++)
        {
            if(arr[i] % 2 == 0)
            {
                countEven++;
            }
            else
            {
                countOdd++;
            }
        }
        System.out.print("Count of Even Elements : " + countEven +
                " \nCount of Odd Elements : " + countOdd);
        System.out.println();
    }

    // Count positive, negative and zero elements.
    public static void elementStatus()
    {
        int arr[] = {9,8,3,1,0,0,12,0,-2,0,-3,-5,-6};
        int countPositive = 0;
        int countNegative = 0;
        int countZero = 0;
        for(int i = 0; i < arr.length; i++)
        {
            if(arr[i] > 0)
            {
                countPositive++;
            }
            else if(arr[i] < 0)
            {
                countNegative++;
            }
            else
            {
                countZero++;
            }
        }
        System.out.print("Count of Positive Elements : " + countPositive +
                "\nCount of Negative Elements : " + countNegative +
                "\nCount of Zero Elements : " + countZero);
        System.out.println();
    }

    // Search for a given element (Linear Search).
    public static void LinearSearch()
    {
        int arr[] = {21,4,3,9,0,26,89};
        int key = 21;
        boolean isFound = false;

        for(int i = 0; i < arr.length; i++)
        {
            if(arr[i] == key)
            {
                System.out.println("Element Found at index : " + i);
                isFound = true;
                return ;
            }
        }
        if(!isFound)
        {
            System.out.println("Elements Not Found ");
        }
    }

    // Find second-largest element
    public static void secondLargest()
    {
        int arr[] = {36, 35, 1, 10, 34, 1};
       //int arr[] = {10,10,10,10};
       // int[] arr = {35, 10, 20, 5};
        int largest = Integer.MAX_VALUE;
       int secondlargest = Integer.MIN_VALUE;
        boolean foundSecond = false;
        for(int i = 0; i < arr.length; i++)
        {
            if( arr[i] > largest) {
                secondlargest = largest;
                largest = arr[i];
            }
            else if(arr[i] > secondlargest)
            {
                secondlargest = arr[i];
                foundSecond = true;
            }
            else if(arr[i] < largest)
            {
                if(!foundSecond || arr[i] > secondlargest)
                {
                    foundSecond = true;
                }
            }
        }
        if(foundSecond)
        {
            System.out.println("Second Largest Element : " + secondlargest);
        }
        else
        {
            System.out.println("Second Largest Element not found");
        }
    }

    static void main(String[] args)
    {
        printArray();
        sumOfArray();
        averageOfArray();
        largestElementInArray();
        smallestElementInArray();
        countEvenOdd();
        elementStatus();
        LinearSearch();
        secondLargest();
    }
}



// Count occurrences of an element
// Find duplicate elements
// Find unique elements
// Check whether an array is sorted
// Find frequency of each element
// Difference between maximum and minimum