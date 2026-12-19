
package BinaryTree;

class Node {

    int data;
    Node left, right;

    Node(int data) {
        this.data = data;
    }
}

public class height_binary_tree {

    static int height(Node root) {

    	
        if (root == null) {
            return 0;
        }

        int left = height(root.left);
        int right = height(root.right);

        return 1 + Math.max(left, right);
    }

    public static void main(String args[]) {

        Node root = new Node(10);

        root.left = new Node(20);
        root.right = new Node(30);

        root.left.left = new Node(40);
        root.left.right = new Node(50);

        System.out.println(height(root));
    }
}
