package basicofjava;

public class Operators {
    public static void main(String args[]) {
        //Unary operator
        int x = 10;
        System.out.println(x++);//10 (11)
        System.out.println(++x);//12
        System.out.println(x--);//12 (11)
        System.out.println(--x);//10
        int a=10;
        int b=10;
        System.out.println(a++ + ++a);//10+12=22
        System.out.println(b++ + b++);//10+11=21
        int a1=10;
        int b1=-10;
        boolean c=true;
        boolean d=false;
        System.out.println(~a1);//-11 (minus of total positive value which starts from 0)
        System.out.println(~b1);//9 (positive of total minus, positive starts from 0)
        System.out.println(!c);//false (opposite of boolean value)
        System.out.println(!d);//true
        //arthemetic
        int a2=10;
        int b2=5;
        System.out.println(a2+b2);//15
        System.out.println(a2-b2);//5
        System.out.println(a2*b2);//50
        System.out.println(a2/b2);//2
        System.out.println(a2%b2);//0
        System.out.println(10*10/5+3-1*4/2);
        //left shift operator
        System.out.println(10<<2);//10*2^2=10*4=40
        System.out.println(10<<3);//10*2^3=10*8=80
        System.out.println(20<<2);//20*2^2=20*4=80
        System.out.println(15<<4);//15*2^4=15*16=240
        //right shift
        System.out.println(10>>2);//10/2^2=10/4=2
        System.out.println(20>>2);//20/2^2=20/4=5
        System.out.println(20>>3);//20/2^3=20/8=2
        //For positive number, >> and >>> works same
        System.out.println(20>>2);
        System.out.println(20>>>2);
        //For negative number, >>> changes parity bit (MSB) to 0
        System.out.println("Negative number parity check");
        System.out.println(-20>>2);
        System.out.println(-20>>>2);
        //logical & and bitwise &
        int a4=10;
        int b4=5;
        int c4=20;
        System.out.println(a4<b4&&a4<c4);//false && true = false
        System.out.println(a4<b4&a4<c4);//false & true = false
        //logical and doesnt check 2nd condition if first condition is false whereas bitwise always check second condition even if first one is true or false
        int a5=10;
        int b5=5;
        int c5=20;
        System.out.println(a5<b5&&a5++<c5);//false && true = false
        System.out.println(a5);//10 because second condition is not checked
        System.out.println(a5<b5&a5++<c5);//false && true = false
        System.out.println(a5);//11 because second condition is check
        //logical || and bitwise |
        int la=10;
        int lb=5;
        int lc=20;
        System.out.println(la>lb||la<lc);//true || true = true
        System.out.println(la>lb|la<lc);//true | true = true
//||    // logical or doesnt check 2nd cond if first one is true
        System.out.println(la>lb||la++<lc);//true || true = true
        System.out.println(la);//10 because second condition is not checked
        System.out.println(la>lb|la++<lc);//true | true = true
        System.out.println(la);//11 because second condition is checked
        //ternary operator only conditional operator with 3 operands works as if else
        int i=2;
        int j=5;
        int min=(i<j)?i:j;
        System.out.println(min);
        //assignment operator
        int aa=10;
        int ba=20;
        aa+=4;//a=a+4 (a=10+4)
        ba-=4;//b=b-4 (b=20-4)
        System.out.println(aa);
        System.out.println(ba);
        int ka=10;
        ka+=3;//10+3
        System.out.println(ka);
        ka-=4;//13-4
        System.out.println(ka);
        ka*=2;//9*2
        System.out.println(ka);
        ka/=2;//18/2
        System.out.println(ka);


    }

}
