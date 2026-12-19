package Recursion;

public class largest_elment_in_arr {
	static int  largest(int arr[],int index) {
		if (index == arr.length-1) {
			return arr[index];
		}
		int max = largest(arr,index+1);
		if (arr[index] > max) {
			return arr[index];
			
		}
		else {
			return max;
		}
	}
	public static void main(String args[]) {
		int arr[] = {1,2,3,4,5};
		
		System.out.println(largest(arr,0));
	}


}
