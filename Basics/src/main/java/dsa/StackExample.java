package dsa;
class Stack {
     int stack[] = new int[5];
     int top=0;
     //we can take size from user as input also
    public void push(int data) {
        if(top>=stack.length) {
            System.out.println("Stack is Full");
        }
        else {
            stack[top] = data;
            top++;
        }
    }
    public int pop() {
        top--;
       int data = stack[top];
       stack[top]=0;
       return data;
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
public class StackExample {
    public static void main(String[] args) {
      //  Stack nums = new Stack();
        DyanamicStack nums = new DyanamicStack();
        nums.push(15);
        nums.push(11);
        nums.push(3);
        nums.push(44);
        System.out.println("size "+nums.size());
        System.out.println(nums.peek());
        System.out.println(nums.pop());

        nums.show();
        System.out.println("Is empty "+nums.isEmpty());
    }

}
