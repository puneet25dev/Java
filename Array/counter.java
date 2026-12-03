import java.util.Scanner;

public class counter{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);

        System.out.println("Enter the size of array!");
        int size=sc.nextInt();

        int[] arr=new int[size];
        int i=0;

        while(i<arr.length){
            System.out.println("Enter the value of "+ i + "th element");
            arr[i]=sc.nextInt();
            i++;
        }

        for(int j=0;j<arr.length;j++){
            if(j>0 && j<arr.length){
                System.out.print(","+arr[j]);
            }else{
                System.out.print("Array: "+arr[j]);
            }
        }


        // checking occurences
        int count=0;
        System.out.println("\n enter no to check occurence");
        int num=sc.nextInt();

        for(int k=0;k<arr.length;k++){
           
                if(num==arr[k]){
                    count++;
               
            }
        }
        System.out.println("Occurence of "+num+" :"+count);
    }
}