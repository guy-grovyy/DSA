package DSA.Linked_List;
class LinkedList
{
    class Node
    {
        int data;
        Node next;

        Node(int data)
        {
            this.data = data;
            next = null;
        }
    }
    Node head;

    void insertFirst(int data)
    {
        Node newNode = new Node(data);
        newNode.next = head;
        head = newNode;
    }

    void insertEnd(int data)
    {
        Node newNode = new Node(data);
        if(head == null)
        {
            head = newNode;
            return;
        }
        Node temp = head;
        while(temp.next != null)
        {
            temp = temp.next;
        }
        temp.next = newNode;
    }

    void printList()
    {
        Node temp = head;
        while(temp != null)
        {
            System.out.print(temp.data + " -> ");
            temp = temp.next;
        }
        System.out.println("NULL");
    }

    void insertPos(int data, int pos)
    {
        Node newNode = new Node(data);
        Node temp = head;
        int cur = 1;
        while(cur != pos -1 && temp != null)
        {
            temp = temp.next;
            cur++;
        }
        newNode.next = temp.next;
        temp.next = newNode;
    }
}

class List{
    public static void main(String[] args) {
        LinkedList list = new LinkedList();
        list.printList();
        list.insertFirst(5);
        list.printList();
        list.insertFirst(6);
        list.printList();
        list.insertEnd(77);
        list.printList();
        list.insertPos(55, 3);
        list.printList();
    }
}

