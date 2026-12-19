
package stack;

import java.util.Scanner;

public class stack_creation {

    static int arr[] = new int[5];
    static int top = -1;

    static void push(int val) {
        if (top == 4) {
            System.out.println("Stack is full");
        }
        else {
            top++;
            arr[top] = val;
        }
    }

    static void pop() {
        if (top == -1) {
            System.out.println("Stack is empty");
        }
        else {
            System.out.println("Deleted: " + arr[top]);
            top--;
        }
    }

    static void search(int val) {
        for (int i = top; i >= 0; i--) {
            if (arr[i] == val) {
                System.out.println("Element found");
                return;
            }
        }
        System.out.println("Element not found");
    }

    static void display() {
        if (top == -1) {
            System.out.println("Stack is empty");
        }
        else {
            for (int i = top; i >= 0; i--) {
                System.out.println(arr[i]);
            }
        }
    }

    public static void main(String args[]) {

        Scanner sc = new Scanner(System.in);

        push(10);
        push(20);
        push(30);

        display();

        pop();

        search(10);

        display();
    }
}
