package newpolymorphism;

public class testpolymorphism {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		polymorphism pm=new polymorphism("vaishali",1298,98,"pune");
		pm.setName("vaishali");
		String name=pm.getName();
		System.out.println("name="+name);
		
		pm.setRoll(2837);
		int roll=pm.getRoll();
		System.out.println("rollno"+roll);
		
		pm.setMark(98);
		int mark=pm.getMark();
		System.out.println("mark="+mark);
		
		pm.setCity("pune");
		String city=pm.getCity();
		System.out.println("city="+city);
		System.out.println("*******************************************************************");
	 
		
    pm.add(12, 12);
		pm.sub(12, 6);
		pm.multi(12,6);
		pm.div(12, 3);;
	}
}
