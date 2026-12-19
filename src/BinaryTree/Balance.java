
package BinaryTree;

class Node {

    int data;
    Node left, right;

    Node(int data) {
        this.data = data;
    }
}

public class Balance {

    static int balance(Node root) {

        if (root == null) {
            return 0;
        }

        int left = balance(root.left);

        if (left == -1) {
            return -1;
        }

        int right = balance(root.right);

        if (right == -1) {
            return -1;
        }

        if (Math.abs(left - right) > 1) {
            return -1;
        }

        return 1 + Math.max(left, right);
    }

    public static void main(String args[]) {

        Node root = new Node(10);

        root.left = new Node(20);
        root.right = new Node(30);

        root.left.left = new Node(40);
        root.left.right = new Node(50);

        if (balance(root) == -1) {
            System.out.println("Not Balanced");
        } else {
            System.out.println("Balanced");
        }
    }
}
