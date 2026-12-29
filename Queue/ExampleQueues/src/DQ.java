public class DQ
{
    // Step 1 : Declare variables
    int front;
    int rear ;
    int size;
    int deque[];

    public DQ(int size)
    {
        this.size = size;
        deque = new int[size];
        // init q is empty
        front = -1;
        rear = -1;
    }

    // insert from front
    public void insertFront(int value)
    {
        // step1 : check overflow
        if((front == 0 && rear == size -1) || (front == rear + 1))
        {
            System.out.println("Deque Overflow");
            return;
        }
        // step 2 : empty queue
        if(front == -1)
        {
            front = rear = 0;
        }
        // step 3 : circular movement
        else if(front == 0)
        {
            front = size - 1;
        }
        // step 4 : Move front backwords else
        else
        {
            front--;
        }
        // step 5 : insert element
        deque[front] = value;
    }

    // insert from rear

    public void insertRear(int value)
    {
        // step 1 : overflow check
        if(( front == 0 && rear == size -1) || (front == rear + 1))
        {
            System.out.println("Overflow");
            return;
        }
        // step 2 : empty queue
        if(front == -1)
        {
            front = rear = 0;
        }
        // step 3 : circular movement
        else if(rear == size -1)
        {
            rear = 0;
        }
        // step 4 : move rear forward
        else
        {
            rear++;
        }
        // step 5: insert elements
        deque[rear] = value;
    }

    // delete from front
    public int deleteFromFront()
    {
        // step 1 : underflow
        if(front == -1)
        {
            System.out.println("Dequeue Underflow");
            return -1;
        }

        int value = deque[front];

        // step 2 : single element
        if(front == rear)
        {
            front = rear - 1;
        }

        // step 3 : circular movement
        else if(front == size -1)
        {
            front = 0;
        }

        // step 4 : move front
        else {
            front++;
        }
        return value;
    }

    // delete from rear
    public int deleteFromRear()
    {
        //step : underflow
        if(rear == -1)
        {
            System.out.println("Dequeue is Underflow kano sede");
            return -1;
        }
        int value = deque[rear];

        // step 2 : single element
        if(front == rear)
        {
            front = rear = -1;
        }
        // step 3 : circular movement
        else if(rear == 0)
        {
            rear = size -1;
        }
        // step 4 : move backwards
        else {
            rear--;
        }
        return value;
    }

    // display()
    public void display()
    {
        if(front == -1)
        {
            System.out.println("Dequeue is Empty ");
            return;
        }

        System.out.println("Dequeue : ");
        // init
        int i = front;
        while(true)
        {
            System.out.println(deque[i] + " ");
            if(i == rear)
                break;
            i = (i + 1) % size;
        }
        System.out.println();
    }
}