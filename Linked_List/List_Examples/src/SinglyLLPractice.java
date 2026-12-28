public class SinglyLLPractice
{
    static Node insertAtStart(int value, Node head)
    {
        Node newNode = new Node();
        newNode.data = value;

        newNode.next = head;
        return newNode;
    }

    static void printList(Node head)
    {
        Node temp = head;
        System.out.print("Head -> ");
        while(temp != null)
        {
            System.out.print(temp.data + " -> ");
            temp = temp.next;
        }
        System.out.println("Null ");
    }

    public void main(String[] args)
    {
        Node head = null;
        printList(head);

        head = insertAtStart(50, head);
        printList(head);

        head = insertAtStart(100, head);
        head = insertAtStart(200, head);
        head = insertAtStart(300, head);
        head = insertAtStart(400, head);
        printList(head);
    }
}
