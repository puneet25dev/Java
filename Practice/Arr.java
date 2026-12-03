public class Arr{
    public static void main(String[] args) {
        int [] arr={1,23,42,54,23,12,67,64,78,76,53};

        int max=Integer.MIN_VALUE;

       

        for(int j=0;j<arr.length;j++){

            if(arr[j]>max){
                max=arr[j];
            }


        }
            System.out.println(max);


    }
}