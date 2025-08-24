package com.tka.aug11;

public class LSG {
	
	    private String name;
		private int runs;
	   	private int wikets;
	     private int jn;
		 private String teamname;

		
		public LSG(String name, int runs, int wikets, int jn, String teamname) {
			super();
			this.name = name;
			this.runs = runs;
			this.wikets = wikets;
			this.jn = jn;
			this.teamname = teamname;
		}
		public String getName() {
			return name;
		}
		public void setName(String name) {
			this.name = name;
		}
		public int getRuns() {
			return runs;
		}
		public void setRuns(int runs) {
			this.runs = runs;
		}
		public int getWikets() {
			return wikets;
		}
		public void setWikets(int wikets) {
			this.wikets = wikets;
		}
		public int getJn() {
			return jn;
		}
		public void setJn(int jn) {
			this.jn = jn;
		}
		public String getTeamname() {
			return teamname;
		}
		public void setTeamname(String teamname) {
			this.teamname = teamname;
		}
		@Override
		public String toString() {
			return "LSG[name=" + name + ", runs=" + runs + ", wikets=" + wikets + ", jn=" + jn + ", teamname="
					+ teamname + "]";
		}



		
	}

