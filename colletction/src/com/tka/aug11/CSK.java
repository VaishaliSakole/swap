package com.tka.aug11;

//import java.util.ArrayList;
//import java.util.LinkedList;
//import java.util.Vector;
public class CSK {
	String name;
	int runs;
	int wikets;
	int jn;
	String teamname;

	
	public CSK(String name, int runs, int wikets, int jn, String teamname) {
		super();
		this.name = name;
		this.runs = runs;
		this.wikets = wikets;
		this.jn = jn;
		this.teamname = teamname;
	}
	@Override
	public String toString() {
		return "CSK [name=" + name + ", runs=" + runs + ", wikets=" + wikets + ", jn=" + jn + ", teamname="
				+ teamname + "]";
	}



	
}
