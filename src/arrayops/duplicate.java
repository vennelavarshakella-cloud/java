package arrayops;

public class duplicate {
	public static void main(String args[]) {
		int arr[] = {1,2,2,4,5,5,5,4,6};
		for(int i=0 ; i<arr.length-1;i++) {
			if(arr[i] == arr[i+1]) {
				if(i == 0 || arr[i]!=arr[i-1]) {
				System.out.println(arr[i]);	
			}
		}
		}
		
	}

}
