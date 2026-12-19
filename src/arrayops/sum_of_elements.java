package arrayops;

public class sum_of_elements {
	public static void main(String args[]) {
		int sum= 0;
		int arr[] = {1,3,4,5,6};
		for(int i =0 ; i<arr.length ; i++) {
			sum += arr[i];
		}
		System.out.println("sum : " + sum);
	}

}
