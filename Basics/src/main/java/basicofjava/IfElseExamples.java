package basicofjava;

public class IfElseExamples {

    public static void main(String[] args) {
        int age=20;
        //checking the age using if loop
        if(age>18){
            System.out.println("Age is greater than 18");
        }
        int number=13;
        //Check if the number is divisible by 2 or not   using if-else loop

        if(number%2==0){
            System.out.println("even number");
        }else{
            System.out.println("odd number");
        }
        //if-else-if ladder
        int marks=65;

        if(marks<50){
            System.out.println("fail");
        }
        else if(marks>=50 && marks<60){
            System.out.println("D grade");
        }
        else if(marks>=60 && marks<70){
            System.out.println("C grade");
        }
        else if(marks>=70 && marks<80){
            System.out.println("B grade");
        }
        else if(marks>=80 && marks<90){
            System.out.println("A grade");
        }else if(marks>=90 && marks<100){
            System.out.println("A+ grade");
        }else{
            System.out.println("Invalid!");
        }

        //nested-if
        int age1=20;
        int weight=80;
        //applying condition on age and weight
        if(age1>=18){
            if(weight>50){
                System.out.println("You are eligible to donate blood");
            }
        }



    }


}
