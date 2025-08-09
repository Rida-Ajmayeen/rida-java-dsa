package algos.searching;

public class StringStack {

    static final int MAX_SIZE = 100;
    private String[] arr = new String[MAX_SIZE];
    private int top = -1; // The Stack is empty in the beginning

    public void push(String data) {
        if (top == MAX_SIZE - 1) {
            System.out.println("Stack overflow.");
            return;
        }
        arr[++top] = data;
        System.out.println("Pushed: " + data + " onto the stack.....!");
    }

    public String pop() {
        if (top == -1) {
            System.out.println("Stack Underflow");
            return null;
        }
        String popped = arr[top--];
        return popped;
    }

    public String peek() {
        if (top == -1) {
            System.out.println("Stack Underflow");
            return null;
        }
        return arr[top];
    }

    public boolean isFull() {
        return (top == MAX_SIZE - 1);
    }

    public boolean isEmpty() {
        return (top == -1);
    }

    public int size() {
        return top + 1;
    }

    public void displayStack() {
        if (top == -1) {
            System.out.print("Stack UnderFlow");
            return;
        }
        for (int i = 0; i <= top; i++) {
            System.out.println(arr[i] + " "); // ✅ Fixed missing semicolon
        }
    }

    public static void main(String[] args) {
        StringStack stack = new StringStack();
        stack.push("Avocado");
        stack.push("Apple");
        stack.push("Mango");

        System.out.println("Current size: " + stack.size());

        String popped = stack.pop();
        System.out.println("Popped: " + popped);

        stack.push("Pineapple");
        stack.push("Orange");
        stack.push("Banana");

        stack.displayStack();
        System.out.println("Top element: " + stack.peek());
    }
}
