package classes.MyStack.MyArrayStack;

public class MyArrayStack<Item> {
    private int capacity;
    private int size = 0;
    private Object[] arr;

    public MyArrayStack() {
        capacity = 10;
        arr = (Item[]) new Object[10];
    }

    public MyArrayStack(int capacity) {
        if (capacity < 0)
            throw new IllegalArgumentException("Capacity cannot be negative.");

        this.capacity = capacity;
        arr = (Item[]) new Object[capacity];
    }

    public MyArrayStack(Item[] arr) {
        if (arr == null)
            throw new IllegalArgumentException("Array cannot be null.");

        this.arr = (Item[]) new Object[10 > arr.length ? 10 : arr.length];
        System.arraycopy(arr, 0, this.arr, 0, arr.length);
        size = arr.length;
    }

    public void push(Item value) {
        if (size == capacity)
            expand();

        arr[size++] = value;
    }

    public Item peek() {
        if (size == 0)
            throw new IllegalStateException("Stack is empty.");

        return (Item) arr[size - 1];
    }

    public Item pop() {
        if (size == 0)
            throw new IllegalStateException("Stack is empty.");

        Item value = (Item) arr[--size];
        arr[size] = null;
        return value;
    }

    private void expand() {
        capacity *= 2;
        Item[] newArr = (Item[]) new Object[capacity];
        System.arraycopy(arr, 0, newArr, 0, arr.length);
        arr = newArr;
    }

    public void clear() {
        for (int i = 0; i < size; i++) {
            arr[i] = null;
        }

        size = 0;
    }

    public boolean contains(Item value) {
        for (int i = 0; i < size; i++) {
            if (arr[i] == value)
                return true;
        }

        return false;
    }

    public int getCapacity() {
        return this.capacity;
    }

    public int getSize() {
        return this.size;
    }

    public boolean isEmpty() {
        boolean empty = size == 0 ? (empty = true) : (empty = false);
        return empty;
    }

    public boolean isFull() {
        boolean full = size == this.capacity ? (full = true) : (full = false);
        return full;
    }

    @Override
    public String toString() {
        String text = "[";
        for (int i = 0; i < size; i++) {
            text += String.valueOf(arr[i]);
            if (i != size - 1)
                text += ", ";
        }
        return text + "]";
    }
    
}
