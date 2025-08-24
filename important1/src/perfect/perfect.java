package perfect;

public class perfect {
	public static boolean isPerfect(int n) {
//		int sum=0;
//		for(int i=1;i<n;i++) {
//			if(n%i==0) {
//				sum=sum+i;
//				
//	
//			}
//		}
//		return sum==n;
//	}
//public static void main(String[] args) {
//	// TODO Auto-generated method stub
//int n=7;
//System.out.println(isPerfect(n)?"ture":"false");
//}
//}
int sum=0;
for(int i=1;i<n;i++) {
	if(n%i==0) {
		sum=sum+i;
		
	}
}
	return sum==n;
	}

	public static void main(String[] args) {
	int n=6;
	System.out.println(isPerfect(n)?"ture":"false");

	}
}