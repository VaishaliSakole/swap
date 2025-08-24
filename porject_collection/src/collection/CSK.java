package collection;

public class CSK {
	void display() {}
	private String name;
	private int jr;
	private int runs;
	private String spacialization;
	private String team_name;
	
	public CSK(String name, int jr, int runs, String spacialization, String team_name) {
		super();
		this.name = name;
		this.jr = jr;
		this.runs = runs;
		this.spacialization = spacialization;
		this.team_name = team_name;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public int getJr() {
		return jr;
	}
	public void setJr(int jr) {
		this.jr = jr;
	}
	public int getRuns() {
		return runs;
	}
	public void setRuns(int runs) {
		this.runs = runs;
	}
	public String getSpacialization() {
		return spacialization;
	}
	public void setSpacialization(String spacialization) {
		this.spacialization = spacialization;
	}
	public String getTeam_name() {
		return team_name;
	}
	public void setTeam_name(String team_name) {
		this.team_name = team_name;
	}
	@Override
	public String toString() {
		return "CSK [name=" + name + ", jr=" + jr + ", runs=" + runs + ", spacialization=" + spacialization
				+ ", team_name=" + team_name + "]";
	}

}

