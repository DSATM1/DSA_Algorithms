public class StockBuySell
{
    public static int getMaxProfit(int prices[])
    {
        int max = 0;
        int min = prices[0];
        int profit = 0;
        int minIndex = 0;
        for(int i = 0; i < prices.length; i++) {
            if (prices[i] < min) {
                minIndex = i;
                min = prices[i];
            }
        }

        for(int j = minIndex; j < prices.length; j++)
        {
//            max = prices[j];
            if(prices[j] > max)
            {
                max = prices[j];
            }
        }
//        profit = max - min;
        return profit = max - min;
    }

    public static void main(String[] args)
    {
//        int prices[] = {7,1,5,3,6,4}; // test case 1
        int prices[] = {2,4,1}; // test case 2
        int result = getMaxProfit(prices); 
        System.out.println(result);
    }
}
