import java.util.Scanner;

public class init {
    public static void main(String[] args) {
        int[] arr = new int[10];

        Scanner sc = new Scanner(System.in);
        for (int i = 0; i < arr.length; i++) {
            System.out.println("Enter element of " + i + "th index");
            arr[i] = sc.nextInt();
        }
        for (int j = 0; j < arr.length; j++) {
            if (j == 0) {
                System.out.print("Array: "+arr[j]);

            } else {
                System.out.print(", " + arr[j]);

            }
        }

        int sum=0;
        double average=0;

        for(int k=0;k<arr.length;k++){
            sum=sum+arr[k];

        }
            average=(double)sum/arr.length;

        System.out.println("\nSum of all element in array is: "+sum + " and average is "+ average);
        sc.close();

    }
}
