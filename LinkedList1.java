//duplications is allowed in linkedlist
//indexing allowed in linked list
//Insertion order  also allowed in linked list
//any number of null  values are allowed in linked list
//all methods like ArrayList are here
//linked list uses node format to store data
//linkedlist is good for storing insertion and deletion operations

package Collections;
import java.util.LinkedList;
public class LinkedList1 {
public static void main(String[] args) {
LinkedList<Integer> list=new LinkedList<Integer>();
list.add(23);
list.add(34);
list.add(56);
list.add(12);
list.add(76);
list.add(null);
list.add(null);
System.out.println(list);
}
}
