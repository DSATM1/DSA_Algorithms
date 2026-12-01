public class ReverseArray
{
    static void main(String[] suraj)
    {
        int arr[] = {10,20,30,40,50};

        for ( int i = arr.length - 1; i >= 0; i -- )
        {
            System.out.print(arr[i]);

            if ( i > 0)
            {
                System.out.print(",");
            }
        }
    }
}
