package classes;

public abstract class MyAbstractList<Item> implements MyList<Item> {
    protected int size;

    protected MyAbstractList() {
    }

    public void add(Item value){
    }

    public void remove(int index){
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public int getSize() {
        return size;
    }
}