
import java.util.Scanner;

public class SearchIndex{
    public static void main(String[] args) {
        int[] arr={2,4,6,7,8,9};
        Scanner sc =new Scanner(System.in);
        System.out.println("Enter any number to search");
        int num=sc.nextInt();

        for(int i=0;i<arr.length;i++){

            if(arr[i]==num){
                System.out.println(arr[i]+" found at index:"+ i);
            }

        }
    }
}
