package Collections;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.ListIterator;
public class ArrayList2 {
    public static void main(String[] args) {
        // Mixed type ArrayList
        ArrayList<Object> al = new ArrayList<Object>();
        al.add("anjali");
        al.add(1);
        al.add(3);
        al.add(null);
        al.add("ankita");
        al.add(3);
        // String ArrayList
        ArrayList<String> bl = new ArrayList<String>();
        bl.add("anjali");
        bl.add("sakshi");
        bl.add("neha");
        ArrayList<Integer> cl = new ArrayList<Integer>();
        cl.add(7);
        cl.add(6);
        cl.add(4);
        cl.add(2);
        cl.add(2);
        cl.add(1);

        // ---------------- NORMAL FOR LOOP ----------------
        for (int i = 0; i < al.size(); i++) {
            System.out.print(al.get(i) + "   ");//get is for getting values indexwise
        }

        System.out.println();
        System.out.println("==================");

        // ---------------- FOR-EACH LOOP ----------------
        for (String str : bl) {//for(type reference var : arraylist name){}
            System.out.print(str + "   ");
        }

        System.out.println();
        System.out.println("==================");

        // ---------------- ITERATOR ----------------
        Iterator<Object> itr1 = al.iterator();
        while (itr1.hasNext()) {           //hasNext()===>for next element(consition is to still exist)
            System.out.print(itr1.next() + "  ");//to get next element
        }
        System.out.println();
        System.out.println("==================");
        // ---------------- LIST ITERATOR (FORWARD) ----------------
        ListIterator<Object> itr2 = al.listIterator();
        while (itr2.hasNext()) {
            System.out.print(itr2.next() + "  ");
        }

        System.out.println();
        System.out.println("==================");

        // ---------------- LIST ITERATOR (BACKWARD) ----------------
        ListIterator<Object> itr3 = al.listIterator(al.size());
        while (itr3.hasPrevious()) {
            System.out.print(itr3.previous() + "  ");
        }
    }
}
//add() → used to add element into the ArrayList
//Example: al.add(100);  // adds 100 at the end

//add(index, element) → used to add element at specific position
//Example: al.add(0,100);  // adds 100 at index 0


//addAll() → used to add all elements of one list into another list
//Example: al.addAll(bl);  // adds all elements of bl into al

//get() → used to get element from specific index
//Example: al.get(0);  // gets element at index 0

//size() → returns total number of elements in the list
//Example: al.size();  // gives size of list

//remove() → removes element from list
//Example: al.remove(0);  // removes element at index 0

//set() → replaces element at a specific index
//Example: al.set(1, "new");  // replace element at index 1

//isEmpty() → checks list is empty or not
//Example: al.isEmpty();  // true or false

//contains() → checks if element is present or not
//Example: al.contains("anjali");  // true or false

//indexOf() → returns first occurrence index of element
//Example: al.indexOf("anjali");

//lastIndexOf() → returns last occurrence index of element
//Example: al.lastIndexOf("anjali");

//Collections.reverse() → used to reverse the list
//Example: Collections.reverse(al);

//trimToSize() → reduces capacity to current size (saves memory)
//Example: al.trimToSize();

//iterator() → used to traverse elements in forward direction only

//listIterator() → used to traverse in both forward and backward direction
