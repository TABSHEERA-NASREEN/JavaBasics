package multithreading;

public class Example2 {
    public static void main(String[] args) {
        new D().start();
        new E().start();
        new F().start();
    }
}

class D extends Thread {
    public void run() {
        for(int i=1;i<=5;i++){
            if (i == 3) {
                yield();
            }
            System.out.println("i: "+i);
        }
        System.out.println("Class D completed");
    }

}

class E extends Thread {
    public void run() {
        for(int j=1;j<=5;j++){
            if(j==3) {
                try {
                    sleep(1000);
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
            }
            System.out.println("j: "+j);
        }
        System.out.println("Class E completed");
    }
}

class F extends Thread {
    public void run() {
        for(int k=1;k<=50;k++){
            if(k==2) {
                stop();
            }
            System.out.println("k: "+k);
        }
        System.out.println("Class F completed");
    }
}