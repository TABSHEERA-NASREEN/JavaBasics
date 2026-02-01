package basicofjava;

public class LoopsExample {

    public static void main(String[] args) {
        //Code of Java for loop
        for (int i = 1; i <= 10; i++) {
            System.out.println(i);
        }
        //Nested for loop
        for(int i=1;i<=3;i++){
        //loop of j
            for(int j=1;j<=3;j++){
                System.out.println(i+" "+j);
            }//end of i
        }//end of j
        //FOR-EACH loop
        int arr[]={12,23,44,56,78};
        //Printing array using for-each loop
        for(int i:arr){
            System.out.println(i);
        }

        //Using Label for outer and for loop
        aa:
        for(int i=1;i<=3;i++){
            bb:
            for(int j=1;j<=3;j++){
                if(i==2&&j==2){
                    break aa;
                }
                System.out.println(i+" "+j);
            }
        }
        //while loop
        int i=1;
        while(i<=10){
            System.out.println(i);
            i++;
        }
        //do-while loop
        int j=1;
        do{
            System.out.println(j);
            j++;
        }while(j<=10);



    }

}
