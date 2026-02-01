package basicofjava;

public class Student {

    int id;
    String name;
    public static void main(String[] args) {
        Student s1 = new Student();
        System.out.println(s1.id+" "+s1.name);
        s1.id = 22;
        s1.name = "Nasreen";
        System.out.println(s1.id+" "+s1.name);//accessing member through reference variable
    }

}
