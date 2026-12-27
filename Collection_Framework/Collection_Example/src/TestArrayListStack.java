public class TestArrayListStack
{
    static void main(String[] args) {
        ArrayListInStack stack = new ArrayListInStack(5);
        System.out.println(stack.pop());
        stack.push(10);
        System.out.println(stack.peek());
    }
}
