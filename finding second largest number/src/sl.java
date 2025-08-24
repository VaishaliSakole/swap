
public class sl {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int arr[]=new int[5];
		arr[0]=10;
		arr[1]=11;
		arr[2]=23;
		arr[3]=24;
		arr[4]=25;
		arr[5]=30;
		for(int i=0;i<arr.length-1;i++) {
			for(int j=i+1;j<arr.length-1;j++)
			if(arr[i]>arr[j]) {
				System.out.println(arr[i]);
			}
		}
		
	}

}
