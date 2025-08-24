package com.tka.aug12;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.TreeSet;

public class example {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
//      HashSet hs=new HashSet();
//      hs.add(10);
//      hs.add('a');
//      hs.add(true);
//      hs.add(10);
//      hs.add("vaishu");
//      hs.add(10.3);
//      hs.add(-10);
//     for (Object object : hs) {
//		System.out.println(object);
//	}
		Set<Integer>hs=new TreeSet<>();
		hs.add(10);
		hs.add(-10);
		hs.add(1);
		hs.add(50);
		hs.add(600);
		hs.add(64);
		hs.add(42);
//		for (Integer integer : hs) {
//			System.out.println(integer);
//			
//			
//		}
		List<Integer>marks=new ArrayList<>(hs);
		System.out.println(marks.get(marks.size()-1));//toper
		System.out.println(marks.get(marks.size()-2));//toper 2
		System.out.println(marks.get(0));
		System.out.print(marks.get(1));
		int max=marks.get(marks.size()-1);
		
	}

}
