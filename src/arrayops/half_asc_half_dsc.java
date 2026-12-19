package arrayops;

public class half_asc_half_dsc {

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

        // Step 2: Find middle
        int mid = arr.length / 2;

        int right = arr.length - 1;

        // Step 3: Reverse second half
        while(mid < right) {

            int temp = arr[mid];
            arr[mid] = arr[right];
            arr[right] = temp;

            mid++;
            right--;
        }

        // Step 4: Print array
        for(int k = 0; k < arr.length; k++) {

            System.out.print(arr[k]+ " ");
        }
    }
}