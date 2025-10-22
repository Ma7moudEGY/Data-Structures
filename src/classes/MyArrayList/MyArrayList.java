package classes.MyArrayList;
import classes.MyAbstractList;

public class MyArrayList<Item> extends MyAbstractList<Item> {
    private Object[] arr;
    private int size = 0;
    private int capacity;

    public MyArrayList() {
        this.capacity = 10;
        arr = (Item[]) new Object[capacity];
    }

    public MyArrayList(int capacity) {
        if (capacity < 0) {
            throw new IllegalArgumentException("Capacity cannot be negative.");
        }
        this.capacity = capacity;
        arr = (Item[]) new Object[capacity];
    }

    @Override
    public Item get(int index) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("Index: " + index + ", Size: " + size);
        }

        return (Item) arr[index];
    }

    @Override
    public void set(int index, Item value) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("Index: " + index + ", Size: " + size);
        }
        arr[index] = value;
    }

    @Override
    public void add(Item value) {
        arr[size++] = value;
        if (size == capacity)
            expand();
    }

    @Override
    public void add(int index, Item value) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("Index: " + index + ", Size: " + size);
        }
        if (size == capacity)
            expand();

        for (int i = size; i > index; i--) {
            arr[i] = arr[i - 1];
        }

        arr[index] = value;
        size++;
    }

    @Override
    public void remove(int index) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("Index: " + index + ", Size: " + size);
        }
        arr[index] = null;

        for (int i = index; i < size - 1; i++) {
            arr[i] = arr[i + 1];
        }
        size--;
    }

    @Override
    public void clear() {
        for (int i = 0; i < size; i++) {
            arr[i] = null;
        }

        size = 0;
    }

    @Override
    public boolean contains(Item value) {
        for (int i = 0; i < size; i++) {
            if (arr[i] == value)
                return true;
        }

        return false;
    }

    @Override
    public int indexOf(Item value) {
        for (int i = 0; i < size; i++) {
            if (arr[i] == value)
                return i;
        }

        return -1;
    }

    @Override
    public int lastIndexOf(Item value) {
        for (int i = size - 1; i > -1; i--) {
            if (arr[i] == value)
                return i;
        }

        return -1;
    }

    public Item pop() {
        if (size == 0)
            throw new IllegalStateException("ArrayList is empty.");
            
        Item value = (Item) arr[size - 1];
        remove(size - 1);
        return value;
    }

    public boolean isEmpty() {
        boolean empty = size == 0 ? (empty = true) : (empty = false);
        return empty;
    }

    public boolean isFull() {
        boolean full = size == this.capacity ? (full = true) : (full = false);
        return full;
    }

    private void expand() {
        capacity *= 2;
        Item[] newArr = (Item[]) new Object[capacity];
        System.arraycopy(arr, 0, newArr, 0, arr.length);
        arr = newArr;
    }

    public void shrink() {
        capacity /= 2;
        Item[] newArr = (Item[]) new Object[capacity];
        for (int i = 0; i < size; i++) {
            newArr[i] = (Item) arr[i];
        }

        arr = newArr;
    }

    public int getCapacity() {
        return this.capacity;
    }

    @Override
    public int getSize() {
        return this.size;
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
