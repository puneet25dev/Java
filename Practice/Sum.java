import java.util.*;
public class Sum {
    public int Sum(int a,int b){
        return a+b;
    }

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        Sum obj1 =new Sum();
        int a=sc.nextInt();
        int b=sc.nextInt();
        int result=obj1.Sum(a,b);
        System.out.println(result);
    }
}
