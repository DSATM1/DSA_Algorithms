public class CQ_Asignment
{
    // Count the number of elements (size()).
    public static void countSizeOfCQ(CircularQueueSM q)
    {
        // check if the queue is empty or not
        if(q.isEmpty())
        {
            System.out.println("Queue is Empty");
            return;
        }

        int count = 0;

        // from 0 index to last index full size
        for(int i = q.front+1; i <= q.rear + 1; i++ )
        {
            // incr the count
            count++;
        }

        // print or display the count
        System.out.println("Count of Elements : " + count);
    }

    // Search for a given element.
    public static boolean isKeyPresent(CircularQueueSM q)
    {
        if(q.isEmpty())
        {
            System.out.println("Queue is Empty Please Fill the Queue so i can search the elements ");
            return false;
        }

        // init as false bcz still we couldn't find the key
        boolean keyFound = false;

        // init key value
        int key = 200;

        // 0 to end
        for(int i = q.front+1; i <= q.rear; i++)
        {
            // q.arrayof queue of i if it matches with key
            if(q.queue[i] == key)
            {
                // key becomes true
                keyFound = true;
            }
        }

        // return to caller
        return keyFound;
    }

    // Find the maximum element.
    public static void getMaxElement(CircularQueueSM q)
    {
        if(q.isEmpty())
        {
            System.out.println("Queue is Empty");
            return;
        }

        int max = q.queue[(q.front+1) % q.size];
        for(int i = q.front + 1; i <= q.rear; i++)
        {
            if(q.queue[i] > max)
            {
                max = q.queue[i];
            }

            if(i == q.rear)
                break;
        }

        System.out.println("Max Elements in Queue is : " + max);
    }

    // Find the minimum element.
    public static void getMinElement(CircularQueueSM q)
    {
        if(q.isEmpty())
        {
            System.out.println("Queue is Empty");
            return;
        }

        int min = q.queue[(q.front+1) % q.size];
        for(int i = q.front + 1; i <= q.rear; i++)
        {
            if(q.queue[i] < min)
            {
                min = q.queue[i];
            }
            if(i == q.rear)
                break;
        }

        System.out.println("Min Elements in Queue is : " + min);
    }

    // Calculate the sum of all elements.
    public static void getSumOfElements(CircularQueueSM q)
    {
        if(q.isEmpty())
        {
            System.out.println("Queue is Empty");
            return;
        }
        int sum = 0;
        for(int i = q.front + 1; i <= q.rear;i++)
        {
            sum = sum + q.queue[i];
        }
        System.out.println("Sum of Elements : " + sum);
    }

    // Calculate the average.
    public static double getAverageOfElements(CircularQueueSM q)
    {
        double avg = 0;
        int sum = 0;
        if(q.isEmpty())
        {
            System.out.println("Queue is Empty");
            return -1;
        }

        for(int i = q.front + 1; i <= q.rear; i++)
        {
            sum = sum + q.queue[i];
        }

        avg = sum/q.queue.length;
        return avg;

    }

    static void main(String[] args)
    {
        CircularQueueSM q = new CircularQueueSM(5);

        q.enqueue(10);
        q.enqueue(20);
        q.enqueue(30);
        q.enqueue(40);
//        q.enqueue(5); // test case for min element
//        q.enqueue(110); // test case for max Element
//        q.enqueue(200); // test case for key present or not

        System.out.println();
        countSizeOfCQ(q);

        System.out.println();
        System.out.println("Is Key Present in the Queue : " + isKeyPresent(q));

        System.out.println();
        getMaxElement(q);

        System.out.println();
        getMinElement(q);

        System.out.println();
        getSumOfElements(q);

        System.out.println();
        System.out.println("Average of Elements : " + getAverageOfElements(q));

    }
}


//    Count even and odd elements.
//    Check whether the queue is sorted.
//    Reverse display (without modifying the queue).
