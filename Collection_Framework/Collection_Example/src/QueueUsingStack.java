import java.util.ArrayDeque;
import java.util.Deque;

public class QueueUsingStack
{

    public void enqueue(Integer data)
    {
        // simply add to stack
        addStack.push(data);
    }

    public Integer dequeue()
    {
        if(!removeStack.isEmpty())
        {
            return removeStack.pop();
        }

        if(addStack.isEmpty() && removeStack.isEmpty())
        {
            return -1;
        }

        if(removeStack.isEmpty())
        {
            while (!addStack.isEmpty())
            {
                removeStack.push(addStack.pop());
            }
        }
        return removeStack.pop();
    }

    public Integer peek()
    {
        if(!removeStack.isEmpty())
        {
            return removeStack.pop();
        }

        if(addStack.isEmpty() && removeStack.isEmpty())
        {
            return -1;
        }

        if(removeStack.isEmpty())
        {
            while(!addStack.isEmpty())
            {
                removeStack.push(addStack.pop());
            }
        }
        return removeStack.peek();
    }

    Deque<Integer> addStack = new ArrayDeque<>();
    Deque<Integer> removeStack = new ArrayDeque<>();
}
