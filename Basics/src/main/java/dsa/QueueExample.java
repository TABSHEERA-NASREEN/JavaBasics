package dsa;

class Queue {
    int[] queue =  new int[5];
    int size;
    int front;
    int rear;
    public void enQueue(int data) {
       queue[rear] = data;
       rear = (rear+1)%5;
       size++;
    }

    public void show(){
        System.out.println("Elements");
        for(int i=0;i<size;i++){
            System.out.print(queue[(front+i)%5]+" ");
        }
    }

    public int deQueue() {
        int data = queue[front];
        front++;
        size--;
        return data;
    }
    public int size() {
        return size;
    }
    public boolean isEmpty() {
        return size==0;
    }

    public boolean isFull() {
        return size==5;
    }
}


public class QueueExample {
    public static void main(String[] args) {
        Queue q = new Queue();
        q.enQueue(5);
        q.enQueue(3);
        //q.show();
        q.enQueue(4);
        q.enQueue(1);
        q.deQueue();
        q.deQueue();
        q.show();
    }
}
