package com.tka.aug13;

import java.util.HashMap;
import java.util.Map;

public class level2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
Map<Integer,Student>studentdb=new HashMap<>();
studentdb.put(1,new Student(9,"jay"));
studentdb.put(2,new Student(6,"VIRU"));
studentdb.put(3,new Student(9,"gabber"));
studentdb.put(4,new Student(3,"basenti"));
for(int r:studentdb.keySet()) {
	if(r<=4) {
		System.out.println(studentdb.get(r).getRoll()+"------->"+studentdb.get(r).getName());
	}
}
	}

}
