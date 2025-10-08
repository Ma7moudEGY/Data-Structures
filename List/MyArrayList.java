class MyArrayList<Item> {
    private Object[] arr;
    private int size = 0;
    private int capacity;

    public MyArrayList() {
        this.capacity = 10;
        arr = (Item[]) new Object[capacity];
    }

    public MyArrayList(int capacity) {
        this.capacity = capacity;
        arr = (Item[]) new Object[capacity];
    }

    public Item get(int index) {
        return (Item) arr[index];
    }

    public void set(int index, Item value) {
        arr[index] = value;
    }

    public void add(Item value) {
        arr[size++] = value;
        if (size == capacity)
            expand();
    }

    public void add(int index, Item value) {
        if (size == capacity)
            expand();

        for (int i = size; i > index; i--) {
            arr[i] = arr[i - 1];
        }

        arr[index] = value;
        size++;
    }

    public void remove(int index) {
        arr[index] = null;
        size--;
    }

    public Item pop() {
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
        for (int i = 0; i < size; i++) {
            newArr[i] = (Item) arr[i];
        }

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

    public static void main(String[] args) {
        MyArrayList<Integer> myList = new MyArrayList<Integer>(5);
        myList.add(0);
        myList.add(1);
        myList.add(2);
        myList.add(4);
        myList.add(5);
        myList.add(6);
        myList.add(3, 3);


        System.out.println(myList);
    }
}
