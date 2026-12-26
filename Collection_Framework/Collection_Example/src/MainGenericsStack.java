public class MainGenericsStack
{
    public static void main(String[] args)
    {
        GenericsStack<Integer> integerStack = new GenericsStack<>(5);
        integerStack.push(10);
        integerStack.push(20);
        integerStack.push(30);

        System.out.println("Top integer: " + integerStack.stackTop());
        System.out.println("Popped integer: " + integerStack.pop());
        integerStack.display();

        GenericsStack<String> stringStack = new GenericsStack<>(3);
        stringStack.push("Java");
        stringStack.push("Generics");

        System.out.println("Top string: " + stringStack.stackTop());
        System.out.println("Popped string: " + stringStack.pop());
        stringStack.display();
    }
}
