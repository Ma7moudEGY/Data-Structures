class MyList<Item> {
    private Object[] arr;
    private int size = 0;
    private int capacity;

    public MyList() {
        this.capacity = 10;
        arr = (Item[]) new Object[capacity];
    }

    public MyList(int capacity) {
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
            text += (String) arr[i];
            if (i != size - 1)
                text += ", ";
        }
        return text + "]";
    }

    public static void main(String[] args) {
        MyList<String> myList = new MyList<String>(4);
        myList.add("Hello");
        myList.add("World");
        myList.add("This");
        myList.add("is");
        System.out.println(myList.getCapacity());
        myList.add("My");
        myList.add("List");
        System.out.println(myList);
        System.out.println(myList.pop());
        myList.pop();
        myList.pop();
        myList.shrink();
        System.out.println(myList.getCapacity());

        System.out.println(myList);
    }
}
