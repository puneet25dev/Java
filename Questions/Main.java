import java.util.Scanner;

public class Main{
    static void printElements(int[] arr){


        for(int i=0;i<arr.length;i++){
            System.out.print(arr[i]+" ");
        }
        System.out.println();

    }

    static int sum(int[] arr){
        int sum=0;
        for(int i=0;i<arr.length;i++){
            sum=sum+arr[i];


        }
        return  sum;
    }

    static double average(int sum,int size){
        double average=(double)sum/size;
        return average;
    }

    static int findLargest(int[] arr){
        int largest=arr[0];

        for(int i=0;i<arr.length;i++){
            if(arr[i]>largest){
                largest=arr[i];
            }
        }
        return largest;
    }

    static int findSmallest(int[] arr){
        int smallest=arr[0];

        for(int i=0;i<arr.length;i++){
            if(arr[i]<smallest){
                smallest=arr[i];
            }
        }
        return smallest;
    }

    static int countEven(int[] arr){
        int count=0;

        for(int i=0;i<arr.length;i++){
            if(arr[i]%2==0){
                count++;
            }
        }
        return count;
    }

    static int countOdd(int[] arr){
        int count=0;

        for(int i=0;i<arr.length;i++){
            if(arr[i]%2!=0){
                count++;
            }
        }
        return count;
    }

    static int searchElement(int[] arr,int element){

        for(int i=0;i<arr.length;i++){
            if(element==arr[i]){
                return i;
            }
        }
        return -1;

    }

    static int[] reverseArray(int[] arr){
        int[] arr_rev=new int[arr.length];
        int j=arr.length-1;
        for(int i=0;i<arr.length;i++){
            arr_rev[j]=arr[i];
            j--;
        }

        
        return arr_rev;
    }

    static int secondLargest(int[] arr){
        int largest=arr[0];
        int count=0;
        for(int i=1;i<arr.length;i++){
            if(arr[i]>=largest){
                largest=arr[i];
                count++;
            }
            
        }
        int second_largest=arr[count-1];
        return second_largest;
    }

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter size of array");
        int size;

        do{
            size=sc.nextInt();
            if(size<0){
                System.out.println("Enter positive number");
            }
        }while(size<0);
      
        int[] arr=new int[size];

        for(int i=0;i<arr.length;i++){
            System.out.println("Enter element of "+ i + " th index");
            arr[i]=sc.nextInt();
        }

        printElements(arr);
        int sum=sum(arr);
        System.out.println("Sum of array : "+sum);

        
        System.out.println("Average : "+average(sum,size));

        int largest=findLargest(arr);
        int smallest=findSmallest(arr);
        System.out.println("Largest: "+ largest);
        System.out.println("Smallest: "+ smallest);
        System.out.println("Count even: "+ countEven(arr));
        System.out.println("Count odd: "+ countOdd(arr));
        System.out.println("Enter element to find");

        int element=sc.nextInt();
        System.out.println("Element found at index "+searchElement(arr, element));
        printElements(reverseArray(arr));
        System.out.println("Second Largest: "+secondLargest(arr));

       
    }
}