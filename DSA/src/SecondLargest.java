public class SecondLargest
{
    public static void main(String[] args)
    {
        int arr[] = {10, 25, 5, 40, 30};

        int First_large = arr[0];
        int Second_large = arr[0];

        for( int i : arr)
        {
            if (i > First_large)
            {
                Second_large = First_large;
                First_large = i;
            }
            else if ( i > Second_large && i !=  First_large)
            {
                Second_large = i;
            }
        }
        System.out.println(Second_large);
    }
}
