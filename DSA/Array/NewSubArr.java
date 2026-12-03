package DSA.Array;
import java.util.*;
public class NewSubArr{
    public static void printSunArr(int number[]){

        for(int i=0;i<number.length;i++){
            System.out.print(number[i]);

        }

    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter length of array!");
        int n=sc.nextInt();
        int number[]=new int[n];
        for(int i=0;i<number.length;i++){
            System.out.println("Enter value of index "+i);
            number[i]=sc.nextInt();
        }
        printSunArr(number);

       
    }
}