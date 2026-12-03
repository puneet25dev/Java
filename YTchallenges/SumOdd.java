import java.util.*;
public class SumOdd{
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter any specified number");

        int num=sc.nextInt();
        System.out.println("Sum of Odd number: " +Sum(num));
        
    

    }

    public static int Sum(int num){
        int sum=0;
        for(int i=1;i<=num;i++){

            if(i%2!=0){
                sum=sum+i;
                
            }

        }
    return sum;

    }
}