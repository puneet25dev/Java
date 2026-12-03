import java.util.*;

public class CountOddEvenDigits{
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);

        System.out.println("Enter any Number");

        int num=sc.nextInt();
        int lastDig;
        int countOdd=0;
        int countEven=0;

        while(num>0){
            lastDig=num%10;
            if(lastDig%2==0){
                countEven++;
            }else{
                countOdd++;
            }
            num=num/10;



        }
        System.out.println(countEven);
        System.out.println(countOdd);
        sc.close();
    }
}