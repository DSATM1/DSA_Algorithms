public class SinglyLinkedList
{
    // Function definition
    static Node insertAtStart(int value, Node currentHead)
    {
        Node newNode = new Node();
        newNode.data = value;
        newNode.next = null;

        // TC 1 = head is null or list is empty
//        if(currentHead == null)
//        {
//            return newNode;
//        }
//        else // TC2 = list is not empty or there are one or more nodes
//        {
//            newNode.next = currentHead;
//            return newNode;
//        }

        if(currentHead != null)
            newNode.next = currentHead;
        return newNode;
    }

    static void printList(Node head)
    {
        Node temp = head;
        System.out.print("Head -> ");

        while (temp != null)
        {
            System.out.print(temp.data + " -> ");
            temp = temp.next;
        }
        System.out.println("null");
    }

    public static void main(String[] args)
    {
        Node head = null;
        printList(head);

        // function invokation
        head = insertAtStart(100,head);
        printList(head);

        head = insertAtStart(101,head);
        head = insertAtStart(102,head);
        head = insertAtStart(103,head);
        head = insertAtStart(104,head);
        head = insertAtStart(105,head);
        head = insertAtStart(106,head);

        printList(head);
    }
}