package arrayops;

import java.util.Arrays;

public class sorted_of_two_arrays {

    public static void main(String[] args) {

        int arr1[] = {1, 3, 5, 6};

        int arr2[] = {3, 4, 7, 8};

        int arr3[] = new int[arr1.length + arr2.length];

        for(int i = 0; i < arr1.length; i++) {
            arr3[i] = arr1[i];
        }

        for(int j = arr1.length; j < arr3.length; j++) {
            arr3[j] = arr2[j - arr1.length];
        }

        Arrays.sort(arr3);

        for(int k = 0; k < arr3.length; k++) {
            System.out.print(arr3[k] + " ");
        }
    }
}