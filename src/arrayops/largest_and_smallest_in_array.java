package arrayops;

public class largest_and_smallest_in_array {
	public static void main(String args[])
	{
		int arr[] = {1,2,3,8,5};
		int max = arr[0];
		for(int i=0;i<arr.length;i++) {
			if (arr[i] > max) {
				max = arr[i];
			}
		}
		int array[] = {1,2,3,8,5};
		int min = array[0];
		for(int i=0;i<array.length;i++) {
			if ( array[i] <  min) {
				min = array[i];
			}
			
		}
		System.out.println(min + " " +max);
	}
		
	}


