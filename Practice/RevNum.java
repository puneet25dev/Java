import java.util.*;

public class RevNum{
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter number");
        int num=sc.nextInt();

        int temp=num;
        int reverseNum=0;
        int rem;
        while(temp>0){
            rem=temp%10;
            reverseNum=reverseNum*10+rem;
            temp=temp/10;
        }
        System.out.println(reverseNum);

        if(reverseNum==num){
            System.out.println(reverseNum+" is palindrom")
        }
        sc.close();
    }
}