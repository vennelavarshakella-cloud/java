package arrayops;

public class largest_element_in_the_array {
	public static void main(String args[])
	{
		int arr[] = {1,2,3,8,5};
		int max = arr[0];
		for(int i=0;i<arr.length;i++) {
			if (arr[i] > max) {
				max = arr[i];
			}
			
		}
		System.out.println(max);
	}

}
