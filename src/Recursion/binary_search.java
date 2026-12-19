package Recursion;


public class binary_search {

    static int binarySearch(int arr[], int low, int high, int target) {

        if (low > high) {
            return -1;
        }

        int mid = (low + high) / 2;

        if (arr[mid] == target) {
            return mid;
        }

        if (arr[mid] > target) {
        	
            return binarySearch(arr, low, mid - 1, target);
        }

        else {
            return binarySearch(arr, mid + 1, high, target);
        }
    }

    public static void main(String args[]) {

        int arr[] = {10, 20, 30, 40, 50, 60};

        int target = 40;

        int result = binarySearch(arr, 0, arr.length - 1, target);
        System.out.println(result);
    }
}
