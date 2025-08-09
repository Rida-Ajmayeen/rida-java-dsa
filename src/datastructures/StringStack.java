package datastructures;

public class StringStack {
	private static final int MAX_SIZE = 100;
	private String[] arr = new String[MAX_SIZE];
	private int top = -1; //The Stack is empty in the beginning
	public void push(String data) {
		if(top == MAX_SIZE - 1) {
			
		System.out.println("Stack overflow.");
		return;
		}
		arr[++top] = data;
		System.out.println("Pushed: " + data + "onto the stack.....!");
	}
	public String pop() {
		if(top == -1) {
			System.out.println("Stack Underflow");
			return null;
		}
		
		
			String popped = arr[top--];
			return popped;
	}
	public String peek() {
		if(top==-1) {
			System.out.println("Stack Underflow");
			return null;
		}
		return arr[top];
	}
	public boolean isFull() {
		return(top == MAX_SIZE -1);
	}
	public boolean isEmpty() {
		return(top==-1);
	}
	public int size() {
		return top + 1;
	}
	public void displayStack() {
		if(top ==-1) {
               System.out.print("Stack UnderFlow");	
               return;
		}
		for (int i =0;)i<=top;i++){
			System.out.println(arr[i] + " ");
		}
		public static void main(String[] args) {
			StringStack stack = new StringStack();
			Stack.push("Avacado");
			Stack.push("apple");
			Stack.push("mango");
			System.out.print(stack.size());
			String popped = stack.pop();
			System.out.println(popped);
			stack.push("Pineapple");
			stack.push("orange");
			stack.push("banana");
			stack.displayStack();
			System.out.println();
            
		}
		
		}
	
	
		
	
		
		
	


