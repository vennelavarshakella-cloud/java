package Recursion;

public class smallest_element {
	static int smallest(int index,int arr[]) {
		if (index == arr.length-1) {
			return arr[index];
		}
		int min = smallest(index+1,arr);
		if (arr[index] < min) {
			return arr[index];
			
			
		}
		else {
			return min;
		}
	}
	public static void main(String args[]) {
		int arr[] = {1,2,3,4,5};
		System.out.println(smallest(0,arr));
	}

}
