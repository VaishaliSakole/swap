package frequant1;
import java.util.Scanner;
public class occurrance {
//	public static char highestcharacter(String str) {
//
//		int[]arr=new int[256];
//		for(int i=0;i<str.length();i++) {
//			arr[str.charAt(i)]+=1;
//			
//		}
//		int max=-1;
//		char c=' ';
//		for(int j=0;j<str.length();j++);{
//		if(max<arr[str.charAt(j)]);{
//		max=arr[str.charAt(j)];
//		c=str.charAt(j);
//	}
//	}
//return c;
//}
//	public static void main(String[] args) {
//		// TODO Auto-generated method stub
//  Scanner s=new Scanner(System.in);
//  String str=s.nextLine();
//  System.out.println(highestcharacter(str));
//	}
//	}
	public static void main(String[]args) {
		String s="welcome to the pune maharastra";
		int totalcount=s.length();
		int totalcount_afterremove=s.replace("a","").length();
		int count=totalcount-totalcount_afterremove;
		System.out.println("number of occurrance a:="+count);
		
	}
	}

