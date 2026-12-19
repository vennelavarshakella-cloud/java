
package BinarySearchTree;

import java.util.Scanner;

class Node {
    int data;
    Node left, right;

    Node(int data) {
        this.data = data;
        this.left = null;
        this.right = null;
    }
}

public class search {

    static boolean Search(Node root, int key) {

        if (root == null) {
            return false;
        }

        if (root.data == key) {
            return true;
        }

        if (key < root.data) {
            return Search(root.left, key);
        }
        else {
            return Search(root.right, key);
        }
    }

    static Node insert(Node root, int data) {

        if (root == null) {
            return new Node(data);
        }

        if (data < root.data) {
            root.left = insert(root.left, data);
        }
        else {
            root.right = insert(root.right, data);
        }

        return root;
    }

    public static void main(String args[]) {

        Scanner sc = new Scanner(System.in);

        Node root = null;

        int n = sc.nextInt();

        for (int i = 0; i < n; i++) {
            root = insert(root, sc.nextInt());
        }

        int key = sc.nextInt();

        System.out.println(Search(root, key));
    }
}
