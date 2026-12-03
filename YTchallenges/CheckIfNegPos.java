import java.util.*;
public class CheckIfNegPos{
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);

        System.out.println("Enter any number");
        int num=sc.nextInt();

        if(num<0){
            System.out.println(num+ " is negative");

        }else if(num>0){
            System.out.println(num +" num is positive");
        }else{
            System.out.println("num is zero");
        }
        sc.close();
    }
}