package classes;

public interface MyList<Item> {
    public void add (Item value);

    public void add(int index, Item value);

    public void clear();

    public boolean contains(Item value);

    public Item get(int index);

    public int indexOf(Item value);

    public boolean isEmpty();

    public int lastIndexOf(Item value);

    public void remove(int index);

    public int getSize();

    public void set(int index, Item value);
}
