import java.util.ArrayList;

/**
 * A simple stack implementation using ArrayList.
 *
 * A stack follows the LIFO rule:
 * Last In, First Out.
 */
public class StackUsingArrayList
{

    private ArrayList<Integer> stack;

    public StackUsingArrayList()
    {
        stack = new ArrayList<>();
    }

    // Adds a value to the top of the stack.
    public void push(int value)
    {
        stack.add(value);
    }

    // Removes and returns the top value from the stack.
    public int pop()
    {
        if (isEmpty())
        {
            System.out.println("Stack is empty");
            return -1;
        }
        int topIndex = stack.size() - 1;
        return stack.remove(topIndex);
    }

    // Returns the top value without removing it.
    public int peek()
    {
        if (isEmpty())
        {
            System.out.println("Stack is empty");
            return -1;
        }
        int topIndex = stack.size() - 1;
        return stack.get(topIndex);
    }

    // Returns true when the stack has no values.
    public boolean isEmpty()
    {
        return stack.isEmpty();
    }

    // Displays the values from top to bottom.
    public void display()
    {
        for (int index = stack.size() - 1; index >= 0; index--)
        {
            System.out.print(stack.get(index) + " ");
        }
    }

    public static void main(String[] args)
    {
        StackUsingArrayList stack = new StackUsingArrayList();

        stack.push(10);
        stack.push(20);
        stack.push(30);

        System.out.print("Stack values : " );
        stack.display();

        System.out.println();
        System.out.println("Top value : " + stack.peek());
        System.out.println("Removed value : " + stack.pop());
        System.out.println("Top value after pop : " + stack.peek());

        System.out.print("Stack values after peek : " );
        stack.display();
    }
}
