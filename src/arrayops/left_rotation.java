package arrayops;

public class left_rotation {

    public static void main(String args[]) {

        int arr[] = {1, 2, 3, 4, 5};
        int n = arr.length;
        int k = 2;

        int arr2[] = new int[n];

        for(int i = 0; i < n; i++) {
            arr2[i] = arr[(i + k) % n];
        }

        for(int i = 0; i < n; i++) {
            System.out.print(arr2[i] + " ");
        }
    }
}