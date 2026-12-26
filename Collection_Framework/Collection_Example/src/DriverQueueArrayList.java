public class DriverQueueArrayList
{
    public static void main(String[] args)
    {
        QueueUsingArrayList queue = new QueueUsingArrayList();

        queue.enqueue(10);
        queue.enqueue(20);
        queue.enqueue(30);

        System.out.print("Queue values : ");
        queue.display();

        System.out.println();
        System.out.println("First value : " + queue.peek());
        System.out.println("Removed value : " + queue.dequeue());

        System.out.print("Queue values after dequeue : ");
        queue.display();
    }
}
