package Collections;
import java.util.ArrayList;
public class Practice extends Object{
public static void main(String[] args){
Sttudent s1=new Sttudent(1,"anju",89.78f);
Sttudent s2=new Sttudent(2,"manju",87.78f);
Sttudent s3=new Sttudent(3,"sanju",86.90f);


    ArrayList<Sttudent>al=new ArrayList<Sttudent>();
    al.add(s1);
    al.add(s2);
    al.add(s3);
    for(int i=0;i<al.size();i++){
System.out.println(al.get(i)+"  ");
    }
}
}
