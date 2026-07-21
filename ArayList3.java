package Collections;
import java.util.ArrayList;
public class ArayList3 {
public  static void main(String[] args) {
	Studentt s1=new Studentt();
	s1.setdata("anjali",1,"mumbai");
//	s1.name="manasi";
//	s1.id=3;
//	s1.address="satara";
	
	 
	Studentt s2=new Studentt();
	s2.setdata("mahi",2,"hydrabad");
//	s2.name="manasi";
//	s2.id=3;
//	s2.address="satara";
	
	
	Studentt s3=new Studentt();
	s3.setdata("sanjali",3,"pune");
//	s3.name="manasi";
//	s3.id=3;
//	s3.address="satara";
	
	Studentt s4=new Studentt();
	s4.setdata("patanjali",4,"goa");
//	s4.name="sanjali";
//	s4.id=4;
//	s4.address="hydrabad";
	
	ArrayList<Studentt>al=new ArrayList<Studentt>();
    al.add(s1);
	al.add(s2);
	al.add(s3);
    al.add(s4);
    
for(int i=0;i<al.size();i++) {
	System.out.println(al.get(i));
}
}
}
