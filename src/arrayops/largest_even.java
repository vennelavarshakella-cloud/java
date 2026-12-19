package arrayops;

public class largest_even {
	public static void main(String args[]) {
		
		int arr[] = { 15,17,18,19,20,34};
		int max=arr[0];
		for(int i = 0; i< arr.length;i++) {
			if ( arr[i] > max && arr[i] % 2==0) {
				max = arr[i];
				
				
					
				
				
				
			}
		}
		System.out.println(max);
		
	}

}
