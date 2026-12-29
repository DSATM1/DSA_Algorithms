public class MainQueueLL
{
    static void main(String[] args)
    {
        QueueInLinkedList q = new QueueInLinkedList();
        System.out.println("---------");
        System.out.println("Initially");
        System.out.println("---------");

        q.display();
        System.out.println();

        System.out.println("IS Queue Empty " +q.isEmpty());
        System.out.println();

        System.out.println("----------");
        System.out.println("Enqueue-- ");
        System.out.println("----------");

        q.enqueue(10);
        q.enqueue(20);
        q.enqueue(30);
        q.enqueue(40);
        q.enqueue(50);
        System.out.println();
        q.display();
        System.out.println();

        System.out.println("Front Element : " + q.peek());
        System.out.println();

        System.out.println("------------");
        System.out.println("Dequeue-----");
        System.out.println("------------");

        System.out.println("Deleted Element : " + q.dequeue());
        System.out.println();

        q.display();
        System.out.println();

        System.out.println("------------");
        System.out.println("Delete All--");
        System.out.println("------------");

        System.out.println(q.dequeue());
        System.out.println(q.dequeue());
        System.out.println(q.dequeue());
        System.out.println(q.dequeue());

        System.out.println();

        q.display();
        System.out.println();

        System.out.println("Queue Empty : " + q.isEmpty());
        System.out.println();

        System.out.println("Try One More Dequeue " + q.dequeue());
        System.out.println();

        System.out.println("Try Peek : " + q.peek());
        System.out.println();

    }
}
