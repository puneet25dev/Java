import java.util.*;

public class SumOfAllDigits{
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);

        System.out.println("Enter any number");

        

        int num=sc.nextInt();
        if(num<0){
            num=Math.abs(num);
        }
        int lastDig;
        int sumofdigits=0;

        while(num>0){
            lastDig=num%10;
            sumofdigits+=lastDig;
            num/=10;
            
        }
        System.out.println(sumofdigits);
        sc.close();
    }
}