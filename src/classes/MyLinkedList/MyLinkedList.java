package classes.MyLinkedList;

import classes.MyAbstractList;
import classes.helperClasses.Node;

public class MyLinkedList<Item> extends MyAbstractList<Item> {
    private Node<Item> first;
    private int size = 0;

    public MyLinkedList() {   
    }

    public MyLinkedList(Item data) {
        first = new Node<Item>(data);
        size = 1;
    }

    @Override
    public void add(Item value) {
        Node<Item> newPtr = new Node<Item>(value);
        Node<Item> prePtr = first;

        for (int i = 0; i < size - 1; i++)
            prePtr = prePtr.next;

        if (size == 0)
            first = newPtr;

        else {
            newPtr.next = prePtr.next;
            prePtr.next = newPtr;
        }
        size++;
    }

    @Override
    public void add(int index, Item value) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("Index: " + index + ", Size: " + size);
        }
        Node<Item> newPtr = new Node<Item>(value);
        Node<Item> prePtr = first;
        if (index == 0) {
            newPtr.next = first;
            first = newPtr;
        }

        else {
            for (int i = 1; i < index; i++)
                prePtr = prePtr.next;

            newPtr.next = prePtr.next;
            prePtr.next = newPtr;
        }

        size++;
    }

    @Override
    public void remove(int index) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("Index: " + index + ", Size: " + size);
        }
        Node<Item> prePtr = first;

        if (index == 0)
            first = first.next;

        else {
            for (int i = 1; i < index; i++)
                prePtr = prePtr.next;

            prePtr.next = prePtr.next.next;
        }
        size--;
    }

    @Override
    public void clear() {
        first = null;
        size = 0;
    }

    @Override
    public void set(int index, Item value) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("Index: " + index + ", Size: " + size);
        }
        Node<Item> n = first;

        for (int i = 1; i < index; i++)
            n = n.next;

        n.data = value;
    }

    @Override
    public Item get(int index) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("Index: " + index + ", Size: " + size);
        }
        Node<Item> prePtr = first;

        for (int i = 1; i < index; i++)
            prePtr = prePtr.next;

        return prePtr.getData();
    }

    @Override
    public boolean contains(Item value) {
        Node<Item> n = first;
        while (n.next != null) {
            if (n.data == value)
                return true;

            n = n.next;
        }
        return false;
    }

    @Override
    public int indexOf(Item value) {
        Node<Item> prePtr = first;

        for (int i = 0; i < size; i++) {
            if (prePtr.getData() == value)
                return i;

            prePtr = prePtr.next;
        }

        return -1;
    }

    @Override
    public int lastIndexOf(Item value) {
        Node<Item> prePtr = first;
        int index = -1;

        for (int i = 0; i < size; i++) {
            if (prePtr.getData() == value)
                index = i;

            prePtr = prePtr.next;
        }

        return index;
    }

    @Override
    public int getSize() {
        return this.size;
    }

    @Override
    public boolean isEmpty() {
        return first == null;
    }

    @Override
    public String toString() {
        Node<Item> n = first;
        String text = "[";
        for (int i = 0; i < size; i++) {
            text += String.valueOf(n.getData());
            n = n.next;
            if (i != size - 1)
                text += ", ";
        }
        return text + "]";
    }
}