package com.tka.aug11;


//import java.util.ArrayList;
//import java.util.LinkedList;
//import java.util.Vector;
public class RCB {
	String name;
	int runs;
	int wikets;
	int jn;
	String teamname;

	
	public RCB(String name, int runs, int wikets, int jn, String teamname) {
		super();
		this.name = name;
		this.runs = runs;
		this.wikets = wikets;
		this.jn = jn;
		this.teamname = teamname;
	}
	@Override
	public String toString() {
		return "RCB [name=" + name + ", runs=" + runs + ", wikets=" + wikets + ", jn=" + jn + ", teamname="
				+ teamname + "]";
	}



	
}
		