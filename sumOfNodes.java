
class Node {
    int data;
    Node Next;

    public Node(int d) {
        this.data = d;
        this.Next = null;
    }
}

class CLL {
    private Node First;

    public CLL() {
        this.First = null;
    }

    public boolean isEmpty() {
        return First == null;
    }

    public void createFirstNode(int value) {
        Node newNode = new Node(value);

        if (isEmpty()) {
            First = newNode;
            newNode.Next = First;
            return;
        }

        Node Current = First;

        while (Current.Next != First) {
            Current = Current.Next;
        }

        newNode.Next = First;
        First = newNode;
        Current.Next = First;
    }

    public void createLastNode(int value) {
        Node newNode = new Node(value);

        if (isEmpty()) {
            First = newNode;
            newNode.Next = First;
            return;
        }

        Node Current = First;

        while (Current.Next != First) {
            Current = Current.Next;
        }

        Current.Next = newNode;
        newNode.Next = First;
    }

    /*public void insertBetween(int found, int insert) {
        if (isEmpty()) {
            return;
        }

        Node Current = First;

        while (Current.data != found) {
            Current = Current.Next;

            if (Current == First) {
                return;
            }
        }

        Node newNode = new Node(insert);
        newNode.Next = Current.Next;
        Current.Next = newNode;
    } */

    public void deleteFirst() {
        if (isEmpty()) {
            return;
        }

        if (First.Next == First) {
            First = null;
            return;
        }

        Node Current = First;

        while (Current.Next != First) {
            Current = Current.Next;
        }

        First = First.Next;
        Current.Next = First;
    }

    public void deleteLast() {
        if (isEmpty()) {
            return;
        }

        if (First.Next == First) {
            First = null;
            return;
        }

        Node Current = First;

        while (Current.Next.Next != First) {
            Current = Current.Next;
        }

        Current.Next = First;
    }

    /*public void deleteBTW(int found) {
        if (isEmpty()) {
            return;
        }

        if (First.data == found) {
            deleteFirst();
            return;
        }

        Node Current = First;

        while (Current.Next != First && Current.Next.data != found) {
            Current = Current.Next;
        }

        if (Current.Next != First) {
            Current.Next = Current.Next.Next;
        }
    } */

    public void sumOfNodes(CLL list) {
        if (isEmpty()) {
            System.out.println(0);
            return;
        }

        int sum = 0;
        Node Current = First;

        do {
            sum += Current.data;
            Current = Current.Next;
        } while (Current != First);

        System.out.println(sum);
    }

    /*public void updateNode(int found, int replace) {
        if (isEmpty()) {
            return;
        }

        Node Current = First;

        do {
            if (Current.data == found) {
                Current.data = replace;
                return;
            }

            Current = Current.Next;
        } while (Current != First);
    } */

    public void displayNode() {
        System.out.println("DISPLAYING LIST:");

        if (isEmpty()) {
            System.out.println("List is Empty");
            return;
        }

        Node Current = First;

        System.out.print(" -> " + Current.data);
        Current = Current.Next;

        while (Current != First) {
            System.out.print(" -> " + Current.data);
            Current = Current.Next;
        }

        System.out.println();
    }
}

class Main {
    public static void main(String[] args) {
        CLL list = new CLL();

        list.createFirstNode(2);
        list.createFirstNode(5);

        list.displayNode();
        list.sumOfNodes(list);

        list.createLastNode(6);
        list.createFirstNode(12);
        list.createLastNode(0);
        list.createLastNode(0);
        list.displayNode();
        list.deleteFirst();
        list.deleteLast();
        list.displayNode();
    }
}
