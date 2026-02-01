import java.util.Scanner;

import static java.lang.Math.floor;

public class CountDigits {
     static int  findDigitsCount(int n ){
        int count =0;
        int x=n;
        while(x!=0) {
            x=x/10;
            count++;
        }
        return count;
    }
    public static int findDigitCountsUsingLength(int n ) {
         String str= Integer.toString(n);
         return str.length();
    }
    public  static int findDigitCountUsingLogarithm(int n) {
         int x = (int) (Math.floor(Math.log(n))+1);
         return x;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Please Enter a number :");
        int n = sc.nextInt();
        int count = findDigitsCount(n);
        System.out.println("Number of digits in "+n+" is "+findDigitsCount(n));
        System.out.println("Number of digits using length of string in "+n+" is "+findDigitsCount(n));
        System.out.println("Number of digits in using logarithm "+n+" is "+findDigitsCount(n));
        sc.close();
    }
}
