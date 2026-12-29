public class MyQueue
{
    private int values[];
    private int size = 0;
    private int first = 0;
    private int last = 0;
    private int count = 0;

    public MyQueue(int sizeofQ)
    {
        this.size = sizeofQ;
        this.values = new int[sizeofQ];
    }

    public int enqueue(int value)
    {
        if(this.count == this.size)
        {
            return -1;
        }
        
        if(this.last == this.size && this.first > 0)
        {
            for(int loop = 0; loop <= this.count; loop++)
            {
                this.values[loop] = this.values[first + loop];
            }
            this.first = 0;
            this.last = this.count;
        }

        this.values[this.last] = value;
        this.last++;
        this.count++;

        return 0;
    }

    public int dequeue()
    {
        if(this.count == 0)
        {
            return - 1;
        }

        int index = this.first;
        this.first++;
        this.count--;
        return this.values[index];
    }
}
