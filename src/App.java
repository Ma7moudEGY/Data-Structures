import classes.MyArrayList.MyArrayList;
import classes.MyLinkedList.MyLinkedList;

public class App {
    public static void main(String[] args) throws Exception {
        // MyArrayList<Integer> myList = new MyArrayList<Integer>(5);
        // myList.add(0);
        // myList.add(1);
        // myList.add(2);
        // myList.add(4);
        // myList.add(5);
        // myList.add(6);
        // myList.add(3, 3);
        // myList.remove(0);

        // System.out.println(myList);

        MyLinkedList<Integer> myList = new MyLinkedList<Integer>();
        myList.add(0);
        myList.add(1);
        myList.add(2);
        myList.add(4);
        myList.add(5);
        myList.add(6);
        myList.add(3, 3);
        myList.remove(0);
        myList.add(3);

        System.out.println(myList);
    }
}