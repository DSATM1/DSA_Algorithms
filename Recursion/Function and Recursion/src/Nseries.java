public class Nseries
{
    static void oneToNseries(int n)
    {
        if(n == 10)
        {
            return;
        }

        System.out.println("Number : " + n );
        oneToNseries(n + 1);
    }

    static void NtoOneseries(int n)
    {
        if(n == 0)
        {
            return;
        }

        System.out.println("Number : " + n );
        NtoOneseries(n - 1);
    }


    public static void main(String[] args)
    {
        oneToNseries(1);
//        NtoOneseries(20);
    }
}
