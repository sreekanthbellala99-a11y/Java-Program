import java.util.*;
public class stackclass {
    int top;
    int cap;
    int[] stack;
    stackclass(int size) {
        cap = size;
        top = -1;
        stack = new int[cap];
    }
    void push(int value) {
        if (top == cap - 1) {
            System.out.println("Stack Overflow! Cannot push " + value);
        } else {
            stack[++top] = value;
            System.out.println(value + " pushed to stack");
        }
    }
    int pop() {
        if (top == -1) {
            System.out.println("Stack Underflow! Cannot pop");
            return -1;
        } else {
            return stack[top--];
        }
    }
    int peek() {
        if (top == -1) {
            System.out.println("Stack is empty");
            return -1;
        } else {
            return stack[top];
        }
    }
    void display() {
        if (top == -1) {
            System.out.println("Stack is empty");
        } else {
            System.out.print("Stack elements: ");
            for (int i = 0; i <= top; i++) {
                System.out.print(stack[i] + " ");
            }
            System.out.println();
        }
    }
    public static void main(String[] args) {
        stackclass st = new stackclass(5);

        st.push(10);
        st.push(20);
        st.push(30);
        st.display();

        System.out.println("Top element: " + st.peek());

        System.out.println("Popped: " + st.pop());
        st.display();
    }
}