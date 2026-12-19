package BinarySearchTree;



import java.util.Scanner;

class Node {
    int data;
    Node left, right;

    Node(int data) {
        this.data = data;
        left = right = null;
    }
}

public class minimum_node {

    static int findmin(Node root) {
        while (root.left != null) {
            root = root.left;
        }
        return root.data;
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

        System.out.println(findmin(root));
    }
}

