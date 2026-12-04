
import java.util.*;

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

    // INSERT FIRST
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

    // INSERT LAST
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

    // DELETE FIRST
    public void deleteFirst() {
        if (isEmpty()) {
            System.out.println("List is Empty");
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

    // DELETE LAST
    public void deleteLast() {
        if (isEmpty()) {
            System.out.println("List is Empty");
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

    public void sumOfNodes() {
        if (isEmpty()) {
            System.out.println("List is Empty");
            return;
        }
        int sum = 0;
        Node Current = First;
        do {
            sum += Current.data;
            Current = Current.Next;
        } while (Current != First);
        System.out.println("Sum of Nodes: " + sum);
    }

    public void createNodeBTW(int found, int insert) {
        if (isEmpty()) {
            System.out.println("List is Empty");
            return;
        }
        Node Current = First;
        while (Current.data != found) {
            Current = Current.Next;
            if (Current == First) {
                System.out.println("Value Not Found!");
                return;
            }
        }
        Node newNode = new Node(insert);
        newNode.Next = Current.Next;
        Current.Next = newNode;
        System.out.println("Node Inserted Successfully!");
    }

    public void countNodes() {
        if (isEmpty()) {
            System.out.println("Total Nodes: 0");
            return;
        }
        int count = 0;
        Node Current = First;
        do {
            count++;
            Current = Current.Next;
        } while (Current != First);
        System.out.println("Total Nodes: " + count);
    }

    public void search(int value) {
        if (isEmpty()) {
            System.out.println("List is Empty");
            return;
        }
        Node Current = First;
        do {
            if (Current.data == value) {
                System.out.println("Value Found!");
                return;
            }
            Current = Current.Next;
        } while (Current != First);
        System.out.println("Value Not Found!");
    }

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
        System.out.println(" -> First");
    }
}

class Main {
    public static void main(String[] args) {
        CLL list = new CLL();
        Scanner s = new Scanner(System.in);
        int choice;
        int value;
        do {
            System.out.println("\n----- Circular List Menu -------");
            System.out.println("1. Insert First");
            System.out.println("2. Insert Last");
            System.out.println("3. Delete First");
            System.out.println("4. Delete Last");
            System.out.println("5. Display List");
            System.out.println("6. Sum of Nodes");
            System.out.println("7. Count Nodes");
            System.out.println("8. Insert After a Value");
            System.out.println("9. Search a Value");
            System.out.println("0. Exit");
            System.out.print("Enter Choice: ");
            choice = s.nextInt();
            switch (choice) {
                case 1:
                    System.out.print("Enter Value: ");
                    value = s.nextInt();
                    list.createFirstNode(value);
                    break;
                case 2:
                    System.out.print("Enter Value: ");
                    value = s.nextInt();
                    list.createLastNode(value);
                    break;
                case 3:
                    list.deleteFirst();
                    break;
                case 4:
                    list.deleteLast();
                    break;
                case 5:
                    list.displayNode();
                    break;
                case 6:
                    list.sumOfNodes();
                    break;
                case 7:
                    list.countNodes();
                    break;
                case 8:
                    System.out.print("Enter Existing Value: ");
                    int found = s.nextInt();
                    System.out.print("Enter New Value: ");
                    int insert = s.nextInt();
                    list.createNodeBTW(found, insert);
                    break;
                case 9:
                    System.out.print("Enter Value to Search: ");
                    value = s.nextInt();
                    list.search(value);
                    break;
                case 0:
                    System.out.println("Program Exited!");
                    break;
                default:
                    System.out.println("Invalid Choice!");
            }
        } while (choice != 0);
    }
}
