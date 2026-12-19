package arrayops;

public class second_largest {
	public static void main(String args[])
	{
		int seclar = 0;
		int arr[] = {1,2,7,5};
		int max = arr[0];
		for(int i=0;i<arr.length;i++) {
			if (arr[i] > max ) {
				seclar = max;
				max = arr[i];
			}
			if(arr[i] < max && arr[i] >= seclar) {
				seclar = arr[i];
			}
			
			
		}
		System.out.println(seclar);
		
	}
	

}
