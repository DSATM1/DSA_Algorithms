import java.util.Scanner;

public class AssignmentQueue
{
    // Reverse display()
    public static void revDisplay(QueueSM queue)
    {
        // check empty bcz if ther is not element in the
        // queue array how can you reverse the array
        if(queue.isEmpty())
        {
            System.out.println("Queue is Empty");
            return;
        }

        // Designing purpose
        System.out.print("Front -> ");

        // start index in last which is rear(size -1)
        // go till first front + 1 and decrease the index
        for(int i = queue.size - 1; i >= queue.front + 1 ; i--)
        {
            // print the output
            System.out.print(queue.queue[i] + " ");
        }
        // Designing purposr
        System.out.print("<- Rear");
    }

    // count the elements in the Queue Array
    public static void countElements(QueueSM queue)
    {
        // first you check the empty bcz if ntg is there how can u count
        if(queue.isEmpty())
        {
            System.out.println("Queue is Empty");
            return;
        }
        // counter bcz we need to count the elements
        int count = 0;

        // loop for traversing
        for(int i = queue.front + 1; i <= queue.rear; i++)
        {
            // incr the count if the 1 step is over (iteration)
            count++;
        }

        // for new line space
        System.out.println();

        // print the output
        System.out.println("Count of Elements : " + count);
    }

    // search the elements in the given queue array
    public static boolean searchElement(QueueSM queue)
    {
        // assume that there is no elements in the array
        boolean result = false;

        // check empty bcz if there is no elements in the
        // queue array how can you find the target or key right..?
        if(queue.isEmpty())
        {
            System.out.println("Queue is Empty");
            return result;
        }
        // key element to search you can also take variable name as target as well
        int key = 30;

        // for traversing need to go to every element
        for(int i = queue.front + 1; i <= queue.rear; i++)
        {
            // condition check for element is matching with key or not
            if(queue.queue[i] == key)
            {
                // make the result true if the key found
                result = true;
            }
        }
        // return to caller
        return result;
    }

    // search position
    public static int searchPosition(QueueSM queue)
    {
        // key value for finding the element
        int key = 2;

        // store the index value and return
        int result = -1;

        // traversing from start to end
        for(int i = queue.front + 1; i <= queue.rear; i++)
        {
            // condition check for element and key
            if(queue.queue[i] == key)
            {
                // store the index value in result
                result = i;
            }
        }
        // now return the result
        return result;
    }

    // count even elements in the Queue Array
    public static void countEvenElements(QueueSM queue)
    {
        // first you check the empty bcz if ntg is there how can u count
        if(queue.isEmpty())
        {
            System.out.println("Queue is Empty");
            return;
        }
        // counter bcz we need to count the elements
        int count = 0;

        // loop for traversing
        for(int i = queue.front + 1; i <= queue.rear; i++)
        {
            // Even check
            if(queue.queue[i] % 2 == 0)
            {
                // incr the count if the 1 step is over (iteration)
                // if u get the even element incr the count
                count++;
            }
        }

        // for new line space
        System.out.println();

        // print the output
        System.out.println("Count of Even Elements : " + count);
    }

    // sum of queue array
    public static int sumOfQueue(QueueSM queue)
    {
        // init sum set to zero
        int sum = 0;

        // traversal
        for(int i = queue.front + 1; i <= queue.rear; i++)
        {
            // add element to sum
            sum = sum + queue.queue[i];
        }

        // get sum and return
        return sum;
    }

    // find max element in queue array
    public static int getMaxElement(QueueSM queue)
    {
        // set first element as max value
        int max = queue.queue[0];

        // traversal
        for(int i = queue.front + 1; i <= queue.rear; i++)
        {
            // condition check
            if(queue.queue[i] > max)
            {
                // set the element to max
                max = queue.queue[i];
            }
        }
        // return the max to caller
        return max;
    }

    // Delete front elements N times
    public static void deleteFrontElementNtimes(QueueSM queue)
    {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Deletetion Time : ");
        int res = sc.nextInt();
        for (int i = queue.front + 1; i <= queue.rear; i++)
        {
            if(queue.queue[i] == res)
            {
                res = queue.dequeue();
            }
        }
        queue.display();
//        System.out.println(res);
    }



    public static void main(String[] args)
    {
        // Create object for QueueSM Class use obj name as queue
        QueueSM queue = new QueueSM(5);

        // insert elements into queue array
        queue.enqueue(1);
        queue.enqueue(2);
        queue.enqueue(3);
        queue.enqueue(4);
        queue.enqueue(5);

        // new line
        System.out.println();

        // function call for rev Display
        revDisplay(queue);

        // new line
        System.out.println();

        // function call for count Elements
        countElements(queue);

        // new line
        System.out.println();

        // function call and print search elements
        System.out.println("Key Element Present : " + searchElement(queue));

        // search postion funcion call and print
        System.out.println("Key Element Found in : " + searchPosition(queue));

        // Even Check Element
        countEvenElements(queue);

        // sum of queue array
        System.out.println("Sum of Queue : " + sumOfQueue(queue));

        //find max element in queue array
        System.out.println("Max Element in Queue Array : " + getMaxElement(queue));

        // delete front elements N times
        // deleteFrontElementNtimes(queue);

    }
}