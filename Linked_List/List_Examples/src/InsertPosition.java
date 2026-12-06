public class InsertPosition
{
    static Node insertAtStart(int data, Node presentNode)
    {
        Node newNode = new Node();
        newNode.data = data;
        newNode.next = null;

        if(presentNode != null)
            newNode.next = presentNode;
        return newNode;
    }

    static void insertAtPosition(int data, int key, Node head)
    {
        Node newNode = new Node();
        newNode.data = data;
        newNode.next = null;

        if(head == null)
        {
            return;
        }

        if(head.next == null)
        {
            head.next = newNode;
        }

        Node keyNode = head;

        while(keyNode.next != null && keyNode.data != key)
        {
            keyNode = keyNode.next;
        }
        newNode.next = keyNode.next;
        keyNode.next = newNode;
    }

    static void printList(Node head)
    {
        // we are printing here so we need to traverse from start to end
        Node temp = head;

        System.out.print("Head -> ");
        while(temp != null)
        {
            System.out.print(temp.data + " -> ");
            temp = temp.next;
        }
        System.out.println("Null ");
    }
    public static void main(String[] args)
    {
        Node head = null;
        printList(head);

        head = insertAtStart(10,head);
        head = insertAtStart(20,head);
        head = insertAtStart(30,head);
        head = insertAtStart(40,head);
        head = insertAtStart(50,head);
        head = insertAtStart(60,head);
        printList(head);

        insertAtPosition(250,20,head);
        printList(head);

        insertAtPosition(350,30,head);
        printList(head);
    }
}
