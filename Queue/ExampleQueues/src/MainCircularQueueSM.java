public class MainCircularQueueSM
{
    static void main(String[] args)
    {
        CircularQueueSM q = new CircularQueueSM(7);

        System.out.println("==== Insert ====");

        q.enqueue(10);
        q.enqueue(20);
        q.enqueue(30);
        q.enqueue(40);
        q.enqueue(50);
        q.enqueue(60);

        System.out.println();

        System.out.println("=== Display ===");
        q.display();

        System.out.println();

        System.out.println("Deleted : " + q.dequeue());
        System.out.println("Deleted : " + q.dequeue());

        System.out.println();

        q.display();

        System.out.println();

        q.enqueue(70);
        q.enqueue(80);

        System.out.println();

        System.out.println("Peek : " + q.peek());
        System.out.println();

        q.display();
    }
}
