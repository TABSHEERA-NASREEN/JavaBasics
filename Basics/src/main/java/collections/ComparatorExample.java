package collections;

import java.util.*;
class Student {
    int age;
    String name;

    @Override
    public String toString() {
        return "Student{" +
                "age=" + age +
                ", name='" + name + '\'' +
                '}';
    }

    public Student(int age, String name) {
        this.age = age;
        this.name = name;
    }
}
public class ComparatorExample {
    public static void main(String[] args){
        List<Integer> nums = new ArrayList<>();
        nums.add(81);
        nums.add(45);
        nums.add(78);
        nums.add(19);
        Comparator<Integer> com = new Comparator<Integer>() {
            @Override
            public int compare(Integer o1, Integer o2) {
                if(o1%10 > o2%10)
                    return 1;
                else
                    return -1;
            }
        };
        Collections.sort(nums,com);
        System.out.println(nums);
        List<String> list= new ArrayList<>();
        list.add("Cherry");
        list.add("music");
        list.add("laptop");
        list.add("new");
        Comparator<String> comp = new Comparator<String>() {
            @Override
            public int compare(String o1, String o2) {
                if(o1.length()>o2.length())
                    return 1;
                else
                    return -1;
            }
        };
        Collections.sort(list,comp);
        System.out.println(list);
        List<Student> students = new ArrayList<>();
        students.add(new Student(29,"Nazi"));
        students.add(new Student(26,"Ravi"));
        students.add(new Student(19,"Preethi"));
        students.add(new Student(31,"Naresh"));
        Comparator<Student> comp1 = new Comparator<Student>() {
            @Override
            public int compare(Student o1, Student o2) {
                if(o1.age > o2.age)
                    return 1;
                else
                    return -1;
            }
        };
        Collections.sort(students,comp1);
        for(Student s:students) {
        System.out.println(s.toString()); }
        //sout

    }
}
