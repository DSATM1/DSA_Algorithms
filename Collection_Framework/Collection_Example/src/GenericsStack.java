public class GenericsStack<T>
{
    private final int size;
    private int top;
    private final Object[] stack;

    public GenericsStack(int size)
    {
        if (size <= 0)
        {
            throw new IllegalArgumentException("Stack size must be greater than zero");
        }

        this.size = size;
        top = -1;
        stack = new Object[size];
    }

    // isEmpty()
    public boolean isEmpty()
    {
        return top == -1;
    }

    // isFull()
    public boolean isFull()
    {
        return top == size - 1;
    }

    // push()
    public void push(T value)
    {
        if(isFull())
        {
            System.out.println("Stack Overflow");
            return;
        }
        top++;
        stack[top] = value;

        System.out.println(value + " Inserted into stack ");
    }

    // pop()
    @SuppressWarnings("unchecked")
    public T pop()
    {
        if(isEmpty())
        {
            System.out.println("Stack is Empty please fill the stack");
            return null;
        }
        T value = (T) stack[top];
        stack[top--] = null;
        return value;
    }

    // stackTop() -- first check stack empty or not
    public T stackTop()
    {
        if(isEmpty())
        {
            System.out.println("Stack is Empty");
            return null;
        }
        return elementAt(top);
    }

    // peek()
    public T peek(int position)
    {
        int index = top - position + 1;
        if(index < 0 || index > top)
        {
            System.out.println("Invalid Position");
            return null;
        }
        return elementAt(index);
    }

    @SuppressWarnings("unchecked")
    private T elementAt(int index)
    {
        return (T) stack[index];
    }

    // display()
    public void display()
    {
        if(isEmpty())
        {
            System.out.println("Stack is Empty");
            return;
        }
        System.out.print("Stack Elements : ");
        for(int i = top; i >= 0; i--)
        {
            System.out.println(stack[i]);
        }
    }
}
