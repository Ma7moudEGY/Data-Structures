package classes.MyLinkedList;

public class Node<Item> {
    Item data;
    Node next;

    public Node(Item data) {
        this.data = data;
    }

    public Item getData() {
        return data;
    }

    public String toString() {
        return String.valueOf(data) + " " + next;
    }
}
