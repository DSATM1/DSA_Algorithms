public class LinkedListJava
{
    static void printList(Node head)
    {
        // you can use directly head or any other var i've used temp
        Node temp = head;

        System.out.print("Head -> ");
        while ( temp != null)
        {
            System.out.print(temp.data + " -> ");
            temp = temp.next;
        }
        System.out.println("Null");
    }

    static Node insertAtStart(int value, Node startHead)
    {
        // creating a new node
        Node newNode = new Node();
        newNode.data = value;
        newNode.next = null;

        if ( startHead != null ) // one or more nodes are exist in same list
            newNode.next = startHead;
        // set starthead to newnode and return to main method
        return newNode;
    }

    static void insertAtPosition(int value, Node Head, int key )
    {
        // create a new node
        Node newNode = new Node();
        newNode.data = value;
        newNode.next = null;

        // test case = 1
        if(Head == null)
        {
            return;
        }

        // keyNode for entering new node at the position
        Node keyNode = Head;

        while ( keyNode != null && keyNode.data != key )
        {
            keyNode = keyNode.next;
        }
        if( keyNode == null)
        {
            System.out.println("Key is not Found ");
            return;
        }

        // connect the nodes
        newNode.next = keyNode.next;
        keyNode.next = newNode;

    }

    static Node insertAtEnd(int value, Node Head)
    {
        // create a new node for inserting at last position
        Node lastNode = new Node();
        lastNode.data = value;
        lastNode.next = null;

        // test case 1
        if( Head == null )
        {
            return lastNode;
        }

        // set temp to head bcz we don't know the previous value in list
        Node temp = Head;

        // now compare temp.next value with null if it not true then go in and traverse
        while(temp.next != null)
        {
            temp = temp.next;
        }

        // set next value to lastnode and return head bcz head is not changing
        temp.next = lastNode;
        return Head;
    }

    public static Node deleteAtstart(Node head)
    {
        if(head == null)
        {
            System.out.println("List is Empty, No node to delete ");
            return null;
        }
        return head.next;
    }

    public static Node deleteKeyNode(int key, Node head)
    {
        if(head == null)
        {
            return null;
        }
        // first node value is key works for single and multiple nodes
        if (head.data == key)
        {
            return head.next;
        }
        else if(head.next == null)
        {
            return head;
        }
        Node prevNode = head;
        Node keyNode = head.next;

        while ( keyNode != null)
        {
            if(keyNode.data == key)
            {
                break;
            }

            prevNode = keyNode;
            keyNode = keyNode.next;
        }

        if (keyNode != null && keyNode.data == key) // crash, many nodes and key is not present
        {
            prevNode.next = keyNode.next;
        }
        return head;
    }

    static Node deleteAtEnd(Node head)
    {
        if(head == null || head == head.next)
        {
            System.out.println("List is Empty, No node to delete ");
            return null;
        }

        Node lastButOne = head;

        while (lastButOne.next.next != null)
        {
            lastButOne = lastButOne.next;
        }
        lastButOne.next = null;
        return head;
    }

    static void testCases()
    {
        // Test case 1 = Empty List
        System.out.println("TC 1 Head and Null");
        Node head = null;
        printList(head);
        System.out.println();

        // Test Case 2 = Single Node
        System.out.println("TC 2 Head Node Null");
        head = insertAtStart(100,head);
        printList(head);
        System.out.println();

        // Test Case 3 = Two Nodes
        System.out.println("TC 3 Head Node Node Null");
        head = deleteAtstart(head);
        head = insertAtStart(100,head);
        head = insertAtEnd(150,head);
        printList(head);
        System.out.println();

        // Test Case 4 = Key Nodes
        System.out.println("TC 4 Key Nodes starting 100 should be deleted ");
        head = deleteKeyNode(100,head);
        printList(head);
        System.out.println();

        // Test Case 5 = Key Node End
        System.out.println("TC 5 Key Nodes second 150 should be deleted but key given 10 so it won't delete ");
        head = deleteKeyNode(10, head);
        printList(head);
        head = deleteAtstart(head);
        System.out.println();

        // Test Case 6 = Many Nodes
        System.out.println("TC 6 Many Nodes ");
        head = insertAtStart(40, head);
        head = insertAtStart(30, head);
        head = insertAtStart(20, head);
        head = insertAtStart(10, head);
        printList(head);
        System.out.println();

        // Test Case 7 = Key nodes start
        System.out.println("TC 7 Key Nodes starting 10 should be deleted ");
        head = deleteKeyNode(10,head);
        printList(head);
        System.out.println();

        // Test Case 8 = Key nodes end
        System.out.println("TC 8 Key Nodes Ending 40 should be deleted ");
        head = deleteKeyNode(40, head);
        printList(head);
        System.out.println();

        // Test Case 9 = Key not found
        System.out.println("TC 9 Key is 80 ");
        head = deleteKeyNode(80,head);
        printList(head);
        System.out.println();
    }

    public static void main(String[] args)
    {
        // creating a first Node
        Node firstNode = new Node();
        firstNode.data = 101;
        firstNode.next = null;

        // creating a second Node
        Node secondNode = new Node();
        secondNode.data = 102;
        secondNode.next = null;

        // creating a third Node
        Node thirdNode = new Node();
        thirdNode.data = 103;
        thirdNode.next = null;

        // connect the both nodes
        firstNode.next = secondNode;
        secondNode.next = thirdNode;

//        System.out.println("Origional List Before Inserting : ");
//        Node head = firstNode;
//        printList(head);
//        System.out.println();
//
//        System.out.println("After Inserting 500 At First Position");
//        head = insertAtStart(500,head);
//        printList(head);
//        System.out.println();
//
//        System.out.println("After Inserting 9000 At Position after 102");
//        insertAtPosition(9000, head, 102);
//        printList(head);
//        System.out.println();
//
//        System.out.println("After Inserting 2345 and 1234 At End Position : ");
//        head = insertAtEnd(2345, head);
//        head = insertAtEnd(1234, head);
//        printList(head);
//        System.out.println();
//
//        System.out.println("After Deleting 500 At start ");
//        head = deleteAtstart(head);
//        printList(head);
//        System.out.println();
//
//        System.out.println("After Delting 1234 At end ");
//        head = deleteAtEnd(head);
//        printList(head);
//        System.out.println();
//
//        System.out.println("After deleting At position 102 ");
//        head = deleteKeyNode(102,head);
//        printList(head);
//        System.out.println();

        testCases();

    }
}
