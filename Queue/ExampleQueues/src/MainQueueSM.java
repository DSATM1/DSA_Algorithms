public class MainQueueSM
{
    static void main(String[] args)
    {
        QueueSM queue = new QueueSM(5);

        System.out.println("---------");
        System.out.println("Initially");
        System.out.println("---------");

        queue.display(); // Queue is Empty

        System.out.println("-----------");
        System.out.println("Empty Check");
        System.out.println("-----------");

        System.out.println("Queue is Empty : " + queue.isEmpty()); // True

        System.out.println("-----------------");
        System.out.println("Enqueue Operation");
        System.out.println("-----------------");

        queue.enqueue(10 );
        queue.enqueue(20 );
        queue.enqueue(30 );
        queue.enqueue(40 );
        queue.enqueue(50);

        System.out.println("-------------");

        queue.display();

        System.out.println();

        System.out.println("-------------");
        System.out.println("First Element");
        System.out.println("-------------");

        System.out.print("First Element is : " + queue.first());

        System.out.println();

        System.out.println("------------");
        System.out.println("Last Element");
        System.out.println("------------");

        System.out.println("Last Element is : " + queue.last());

        System.out.println("-----------------");
        System.out.println("Dequeue Operation");
        System.out.println("-----------------");

        System.out.println(queue.dequeue() + " is Deleted ");
        System.out.println(queue.dequeue() + " is Deleted ");

        System.out.println("----------------------------");
        System.out.println("First Element After Deletion");
        System.out.println("----------------------------");

        System.out.print("First Element is : " + queue.first());

        System.out.println();
        System.out.println("----------------------------");
        System.out.println("Last Element After Deletion");
        System.out.println("----------------------------");

        System.out.println("Last Element is : " + queue.last());

        System.out.println("-----------------");
        System.out.println("Dequeue Remaining");
        System.out.println("-----------------");

        System.out.println(queue.dequeue() + " is Deleted ");
        System.out.println(queue.dequeue() + " is Deleted ");
        System.out.println(queue.dequeue() + " is Deleted ");

        System.out.println("---------------------------");
        System.out.println("After Deletion All Elements");
        System.out.println("---------------------------");

        System.out.println("Queue is Empty : " + queue.isEmpty());
        System.out.println("Queue is Full : " + queue.isFull());
    }
}
