package com.tka.aug12;

import java.util.LinkedHashSet;
import java.util.Set;
import java.util.TreeSet;

public class example2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
Set<Integer>lhs=new LinkedHashSet<>	();
lhs.add(-32);
lhs.add(72);
lhs.add(89);
lhs.add(-96);
lhs.add(0);
System.out.println(lhs);


	Set<Integer>lhs1=new TreeSet<>();
	lhs1.add(72);
	lhs1.add(89);
	lhs1.add(-32);
	lhs1.add(-96);
	lhs1.add(0);
	System.out.println(lhs1);
	}
	
}

