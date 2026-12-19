package BinaryTree;
import java.util.*;
class Node {

    int data;
    Node left, right;

    Node(int data) {
        this.data = data;
    }
}
public class printallrightnodes {

static void printrightnodes(Node root) {

    if (root == null) {
        return;
    }

    Queue<Node> q = new LinkedList<>();

    q.add(root);

    while (!q.isEmpty()) {

        int size = q.size();

        for (int i = 0; i < size; i++) {

            Node current = q.poll();

            if (i == size - 1) {
                System.out.println(current.data);
            }

            if (current.left != null) {
                q.add(current.left);
            }

            if (current.right != null) {
                q.add(current.right);
            }
        }
    }
}
public static void main(String args[]) {

    Node root = new Node(10);

    root.left = new Node(20);
    root.right = new Node(30);

    root.left.left = new Node(40);
    root.left.right = new Node(50);

    printrightnodes(root);

}
}

