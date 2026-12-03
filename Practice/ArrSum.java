import java.util.Scanner;

public class ArrSum{
    public static void main(String[] args) {
        
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the size of array!");
        int size=sc.nextInt();

        int[] arr=new int[size];

        if(size>0){
            for(int i=0;i<arr.length;i++){
            System.out.println("Enter element of "+i+"index: ");
            arr[i]=sc.nextInt();
        }

        }

        int sumofArr=0;
        for(int j=0;j<arr.length;j++){
            sumofArr+=arr[j];
        }

        int average=(sumofArr/arr.length);

        System.out.println("Sum of all element: "+sumofArr);
        System.out.println("Avg of all element: "+average);

    }
}