import java.util.Scanner;

public class ReverseNbr {
    public  static int reverseNbr(int n){
        int reversenbr =0;
        while(n!=0){
            int rem = n%10;
            reversenbr = reversenbr * 10+ rem;
            n=n/10;
        }
        return reversenbr;
    }
    public static String reverseNbr2(int n) {
        String str = Integer.toString(n);
        StringBuilder str2 = new StringBuilder(str);
        str = str2.reverse().toString();
        return str;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a nbr: ");
        int nbr = sc.nextInt();
        System.out.println("Reverse of a number is "+reverseNbr(nbr));
        System.out.println("Reverse of a number is using StringBuilder reverse "+reverseNbr2(nbr));
        sc.close();
    }
}
