package classes.MyStack.MyLinkedStack;

import classes.helperClasses.Node;

public class MyLinkedStack<Item> {
    private Node<Item> first;
    private int size = 0;

    public MyLinkedStack() {
    }

    public MyLinkedStack(Item data) {
        first = new Node<Item>(data);
        size = 1;
    }

    public void push(Item value) {
        Node<Item> newPtr = new Node<Item>(value);

        if (size == 0)
            first = newPtr;

        else {
            newPtr.next = first;
            first = newPtr;
        }
        size++;
    }

    public Item peek() {
        if (size == 0)
            throw new IllegalStateException("Stack is empty.");

        return first.data;
    }

    public Item pop() {
        if (size == 0)
            throw new IllegalStateException("Stack is empty.");

        Item data = first.data;
        first = first.next;
        size--;

        return data;
    }

    public boolean contains(Item value) {
        Node<Item> n = first;
        while (n.next != null) {
            if (n.data == value)
                return true;

            n = n.next;
        }
        return false;
    }

    public void clear() {
        first = null;
        size = 0;
    }

    public int getSize() {
        return this.size;
    }

    public boolean isEmpty() {
        return first == null;
    }

    @Override
    public String toString() {
        Node<Item> n = first;
        String text = "[";
        for (int i = 0; i < size; i++) {
            text += String.valueOf(n.getData());
            if (i != size - 1)
                text += ", ";

            n = n.next;
        }
        return text + "]";
    }
    
}
