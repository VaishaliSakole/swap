package lavel2;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class level {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
Map<String,List<student>>std10_db=new HashMap<>();
List<student>divA=new ArrayList<>();
divA.add(new student(1,"vaishali",89));
divA.add(new student(2,"vaishnavi",90));
divA.add(new student(3,"om",99));
divA.add(new student(4,"akshara",86));
divA.add(new student(5,"adarsh",89));

List<student>divB=new ArrayList<>();
divB.add(new student(1,"sai",98));
divB.add(new student(2,"jay",98));
divB.add(new student(3,"ram",98));
divB.add(new student(4,"atul",98));
divB.add(new student(5,"sakshi",98));

List<student>divC=new ArrayList<>();
divC.add(new student(1,"ramling",98));
divC.add(new student(2,"samarth",98));
divC.add(new student(3,"vikas",98));
divC.add(new student(4,"akash",98));
divC.add(new student(5,"komal",98));

List<student>divD=new ArrayList<>();
divD.add(new student(1,"adu",90));
divD.add(new student(2,"samu",90));
divD.add(new student(3,"ramu",90));
divD.add(new student(4,"arti",90));
divD.add(new student(5,"vaishali",90));


std10_db.put("A", divA);
std10_db.put("B", divB);
std10_db.put("C", divC);
std10_db.put("D", divD);

for(Map.Entry<String,List<student>>entry:std10_db.entrySet()) {
	System.out.println("Division"+entry.getKey()+":");
	for(student s:entry.getValue()) {
		System.out.println(s.getRoll()+"-"+s.getName()+"-"+s.getMarks());
		
	}
	System.out.println();
}
for(Map.Entry<String,List<student>>entry:std10_db.entrySet()) {
	for(student s:entry.getValue()) {
		if(s.getName().equals("vaishali"))
		{
			System.out.println("found the vaishali in division "+entry.getKey()+" with marks"+s.getMarks()+" With roll"+s.getRoll());
			
		}
	}
	}
	for(Map.Entry<String,List<student>>entry:std10_db.entrySet()) {
		for(student s:entry.getValue()) {
			if(s.getName().equals("vaishnavi"))
			{
				System.out.println("found the vaishnavi in division "+entry.getKey()+" with marks"+s.getMarks());
				
			
	
}

		}
	}
	
//	for(Map.Entry<String,List<student>>entry:std10_db.entrySet()) {
// student topper = entry.getValue().stream()
//.max(s1,s2)->Integer.compare(s1.getMarks(),s2.getMarks()).orElse(null);
//if(topper !=null) {
//	System.out.println("Topper of division"+entry.getKey()+"is"+topper.getName()+"with"+topper.getMarks()
//+"marks");
//}

	}

	}

