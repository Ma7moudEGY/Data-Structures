package classes.helperClasses;

public class Node<Item> {
    public Item data;
    public Node next;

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
