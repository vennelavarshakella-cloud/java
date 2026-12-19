package arrayops;

public class smallest_in_array {
	public static void main(String args[])
	{
		int arr[] = {1,2,3,8,5};
		int min = arr[0];
		for(int i=0;i<arr.length;i++) {
			if ( arr[i] <  min) {
				min = arr[i];
			}
			
		}
		System.out.println(min);
	}

}
