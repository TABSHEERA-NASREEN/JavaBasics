package multithreading;

import static java.lang.Thread.MAX_PRIORITY;
import static java.lang.Thread.MIN_PRIORITY;

public class PriorityExample {
    public static void main(String[] args) {
        AA aa = new AA();
        BB bb = new BB();
        CC cc = new CC();
        cc.setPriority(MAX_PRIORITY);
        bb.setPriority(aa.getPriority()+1);
        aa.setPriority(MIN_PRIORITY);

        cc.start();
        aa.start();

        bb.start();


    }
}
class AA extends Thread {
    public void run() {
        System.out.println("Starting Thread A");
        for(int i=1;i<=5;i++){
            System.out.println("i: "+i);
        }
    }
}

class BB extends Thread {
    public void run() {
        System.out.println("Starting Thread B");
        for(int j=1;j<=5;j++){
            System.out.println("j: "+j);
        }
    }
}

class CC extends Thread {
    public void run() {
        System.out.println("Starting Thread C");
        for(int k=1;k<=5;k++){
            System.out.println("k: "+k);
        }
    }
}