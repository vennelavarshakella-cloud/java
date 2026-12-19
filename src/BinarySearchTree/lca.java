
package BinarySearchTree;

public class lca {

    static class Node {
        int data;
        Node left, right;

        Node(int data) {
            this.data = data;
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

    static Node lca(Node root, int a, int b) {

        if (root == null) {
            return null;
        }

        if (a < root.data && b < root.data) {
            return lca(root.left, a, b);
        }

        if (a > root.data && b > root.data) {
            return lca(root.right, a, b);
        }

        return root;
    }

    public static void main(String args[]) {

        Node root = null;

        root = insert(root, 50);
        root = insert(root, 30);
        root = insert(root, 70);
        root = insert(root, 20);
        root = insert(root, 40);
        root = insert(root, 60);
        root = insert(root, 80);

        int a = 20;
        int b = 40;

        Node ans = lca(root, a, b);

        if (ans != null) {
            System.out.println(ans.data);
        }
    }
}
