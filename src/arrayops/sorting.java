package arrayops;

public class sorting {
	public static void main(String[] args) {

        int arr[] = {5, 3, 1, 7, 6};

        // Step 1: Sort in ascending order
        for(int i = 0; i < arr.length; i++) {

            for(int j = i + 1; j < arr.length; j++) {

                if(arr[i] > arr[j]) {

                    int temp = arr[i];
                    arr[i] = arr[j];
                    arr[j] = temp;
                }
            }
        }
        for(int k = 0; k < arr.length; k++) {

            System.out.print(arr[k]+ " ");
        }
        


	}
}
