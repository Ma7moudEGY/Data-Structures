import classes.MyArrayList.MyArrayList;
import classes.MyLinkedList.MyLinkedList;
import classes.MyStack.MyArrayStack.MyArrayStack;
import classes.MyStack.MyLinkedStack.MyLinkedStack;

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
        // myList.clear();
        // System.out.println(myList);

        // MyLinkedList<Integer> myList = new MyLinkedList<Integer>();
        // myList.add(0);
        // myList.add(1);
        // myList.add(2);
        // myList.add(4);
        // myList.add(5);
        // myList.add(6);
        // myList.add(3, 3);
        // myList.remove(0);
        // myList.add(3);

        // System.out.println(myList);
        // myList.clear();
        // System.out.println(myList);

        // MyArrayStack<Integer> myList = new MyArrayStack<Integer>();

        // myList.push(0);
        // myList.push(1);
        // myList.push(2);
        // myList.push(4);
        // myList.push(5);
        // myList.push(6);
        // System.out.println(myList.pop());
        // myList.push(3);

        // System.out.println(myList);
        // myList.clear();
        // System.out.println(myList);

        MyLinkedStack<Integer> myList = new MyLinkedStack<Integer>();
        myList.push(0);
        myList.push(1);
        myList.push(2);
        myList.push(4);
        myList.push(5);
        myList.push(6);
        System.out.println(myList.pop());
        myList.push(3);
        
        System.out.println(myList);
        myList.clear();
        System.out.println(myList);
    }
}