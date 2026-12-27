import java.util.ArrayList;

/**
 * A simple queue implementation using ArrayList.
 *
 * A queue follows the FIFO rule:
 * First In, First Out.
 */
public class QueueUsingArrayList
{
    ArrayList<Integer> queue;

    // Creates an empty queue.
    public QueueUsingArrayList()
    {
        queue = new ArrayList<Integer>();
    }

    // Adds a value at the end of the queue.
    public void enqueue(int value)
    {
        queue.add(value);
    }

    // Removes and returns the first value in the queue.
    public int dequeue()
    {
        if (isEmpty())
        {
            System.out.println("Queue is empty");
            return -1;
        }

        return queue.remove(0);
    }

    // Returns the first value without removing it.
    public int peek()
    {
        if (isEmpty())
        {
            System.out.println("Queue is empty");
            return -1;
        }

        return queue.get(0);
    }

    // Returns true when the queue has no values.
    public boolean isEmpty()
    {
        return queue.isEmpty();
    }

    // Displays the queue from first value to last value.
    public void display()
    {
        for (int index = 0; index < queue.size(); index++)
        {
            System.out.print(queue.get(index) + " ");
        }
    }
}
