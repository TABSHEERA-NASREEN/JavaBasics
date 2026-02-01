package other;

import java.util.ArrayList;
import java.util.List;

public class MemoryLeakExample {
    private static List<Double> list = new ArrayList<>();

    public void populateList() {
        for (int i = 0; i < 1000000; i++) {
            list.add(Math.random());
        }
    }

    public static void main(String[] args) {
        new MemoryLeakExample().populateList();
        // list is never cleared, causing a memory leak
        //list.clear();
    }
}