package Collections;
import java.util.ArrayList;
/*collection is used to store a group of data which can be of any type
collection is used to store objects
collection Framework=>collection is a group of data of any type and the
framework means it provides different types of classes and interfaces to
work with collection*/
//collection introduced in java 1.2/2 version
//collections taking Wrapper class object to store data....
//Wrapper classes==conversion of premitive dtatypes into classes
//Collection uses only wrapper classes objects
//String.system,object classes are present in java.lang package
//integer--->Integer
//float--->Float
//byte--->Byte
//char--->Char
public class ArrayList1{
public static void main(String[] args) {
Integer x=2;
Integer y=4;
//	System.out.println(x+y);1
//	int a=10;
ArrayList<Integer>al=new ArrayList<Integer>();
al.add(x);
al.add(y);
al.add(100);
al.add(23);
System.out.println(al);
}	
}
