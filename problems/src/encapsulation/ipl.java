package encapsulation;

public class ipl {
	int jursey;
	String name;
	int age;
	int delmand;
	int run;
	public ipl(int jursey, String name, int age, int delmand, int run) {
//		super();
		this.jursey = jursey;
		this.name = name;
		this.age = age;
		this.delmand = delmand;
		this.run = run;
	}
	public int getJursey() {
		return jursey;
	}
	public void setJursey(int jursey) {
		this.jursey = jursey;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public int getAge() {
		return age;
	}
	public void setAge(int age) {
		this.age = age;
	}
	public int getDelmand() {
		return delmand;
	}
	public void setDelmand(int delmand) {
		this.delmand = delmand;
	}
	public int getRun() {
		return run;
	}
	public void setRun(int run) {
		this.run = run;
	}
	

}
