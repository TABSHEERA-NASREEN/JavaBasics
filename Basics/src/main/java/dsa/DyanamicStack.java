package dsa;

public class DyanamicStack {
    int capacity = 2;
    int stack[] = new int[capacity];
    int top=0;
    //we can take size from user as input also
    public void push(int data) {
        if(size()==capacity) {
            expand();
        }
        stack[top] = data;
        top++;

    }
    private void expand() {
        int length = size();
        int newStack[] = new int[capacity*2];
        System.arraycopy(stack,0,newStack,0,length);
        stack = newStack;
        capacity *=2;
    }
    public int pop() {
        int data=0;
        if(isEmpty()) {
            System.out.println("Stack is empty");
        } else {
            top--;
             data = stack[top];
            stack[top] = 0;
            shrink();
        }
        return data;
    }
    private void shrink() {
        int length = size();
        if(length<=(capacity/4)) {
            capacity=capacity/2;
        }
        int newstack[] = new int[capacity];
        System.arraycopy(stack,0,newstack,0,length);
        stack = newstack;
    }

    public int peek() {
        return stack[top-1];
    }

    public void show(){
        for(int n: stack) {
            System.out.print(n + " ");
        }
    }

    public int size() {
        return top;
    }
    public boolean isEmpty() {
        return top<=0;
    }

}
