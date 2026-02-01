package basicofjava;

public class Variables {
        static int m=100;//static variable
        void method()
        {
            int n=90;//local variable
        }
        public static void main(String args[])
        {
            int data=50;//instance variable
            // widening
            int a=10;
            float f=a;
            System.out.println(a);
            System.out.println(f);
            //narrowing
            float f1=10.5f;
            //int a=f;//Compile time error
            int a1=(int)f1;
            System.out.println(f1);
            System.out.println(a1);
            //Overflow
            int a2=130;
            byte b=(byte)a;
            System.out.println(a2);
            System.out.println(b);
            //adding lower type
            byte a3=10;
            byte b3=10;
            //byte c=a+b;//Compile Time Error: because a+b=20 will be int
            byte c=(byte)(a3+b3);
            System.out.println(c);

        }


}//end of class

