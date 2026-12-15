import java.util.ArrayDeque;
import java.util.Deque;

public class DequeueDemo
{
    public static void demoDequeue()
    {
        ArrayDeque<Integer> dq = new ArrayDeque<>();


        dq.push(1);
        System.out.println(dq);

        dq.offer(2);
        System.out.println(dq);

        dq.offerFirst(3);
        System.out.println(dq);

        dq.offerLast(4);
        System.out.println(dq);

        // if empty these return null
        System.out.println(dq.poll());

        System.out.println(dq.pollFirst());

        System.out.println(dq.pollLast());

        dq.add(5);
        System.out.println(dq);

        dq.addFirst(6);
        System.out.println(dq);

        dq.addLast(7);
        System.out.println(dq);

        dq.remove();
        System.out.println(dq);

        dq.removeFirst();
        System.out.println(dq);

        dq.removeLast();
        System.out.println(dq);

        System.out.println(dq.pop());

        System.out.println(dq.peek());
    }

    public static void main(String[] args)
    {
        demoDequeue();
    }
}
