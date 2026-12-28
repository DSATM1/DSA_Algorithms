// Circular Queue using Array
// Approach -
// 1. one array location is always left empty --- scrifice
// bcz : to avoid empty or full
// 2. front points to the empty location before the first element(front = 0)
// 3. rear points to the always last inserted element
// empty condition : front == rear
// full condi : (rear + 1) % size == front
// bcz : one location is always empty an array of size N can store only n - 1 element
// TC : Enqueue -- O(1), Dequeue -- O(1)
// SC : O(n)

public class CircularQueueSM
{
    public int q;
    int size ;
    int front;
    int rear;
    int queue[];

    // constructor -- creates a blue print of Circular queue
    // init front = 0, rear = 0
    // empty bcz front == rear
    public CircularQueueSM(int size)
    {
        this.size = size;
        queue = new int [size];
        front = 0;
        rear = 0;
    }

    // check if the queue is full
    // queue becomes full when next posn of rear becomes front
    public boolean isFull()
    {
        return (rear+1) % size == front;
    }

    // check if the queue is empty
    // queue becomes empty when front == rear
    public boolean isEmpty()
    {
        return front == rear;
    }

    // enqueue
    // check if queue is full
    // move rear 1 step
    // insert element
    public void enqueue(int value)
    {
        if(isFull())
        {
            System.out.println("Queue is Full");
            return;
        }
        rear = (rear + 1) % size;
        queue[rear] = value;
    }

    // dequeue
    // check isEmpty
    // move front one step
    // return removed element
    public int dequeue()
    {
        if(isEmpty())
        {
            System.out.println("Queue is Empty");
            return -1;
        }
        front = (front+1) % size;
        return queue[front];
    }

    // return front element
    public int peek()
    {
        if(isEmpty())
        {
            System.out.println("Queue is Empty");
            return -1;
        }
        return queue[(front + 1) % size];
    }

    // display
    public void display()
    {
        if(isEmpty())
        {
            System.out.println("Queue is Empty");
            return;
        }
        int i = (front + 1) % size;
        do
        {
            System.out.println(queue[i] + " ");
            i = (i+1) % size;
        } while(i != (rear + 1) % size);
        System.out.println();
    }
}