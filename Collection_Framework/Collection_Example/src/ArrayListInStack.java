import java.util.ArrayList;

public class ArrayListInStack
{
    int size;
    ArrayList<Integer> stack;

    public ArrayListInStack(int size)
    {
        this.size = size;
        stack = new ArrayList<>(size);
    }

    boolean isEmpty()
    {
        // stack.size() > 0
        return stack.isEmpty();
    }

    boolean isFull()
    {
        return stack.size() == this.size;
    }

    void push(int value)
    {
        if(isFull())
        {
            System.out.println("Stack is Full");
            return;
        }

        stack.add(value);
        stack.add(value);
        stack.add(value);
        stack.add(value);
    }

    int pop()
    {
        if(isEmpty())
        {
            System.out.println("Stack is Empty");
            return -1;
        }

        int value = stack.removeLast();
        return value;
    }

    int peek()
    {
        return stack.getLast();
    }
}
