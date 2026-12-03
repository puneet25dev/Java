import java.util.*;

public class Fact {
    public static void main(String args[]) {

        Scanner sc = new Scanner(System.in);
        System.out.println("Enter any number to print factorial");

        int num = sc.nextInt();
        System.out.println( " = "+calcFact(num));
    }

    public static int calcFact(int num) {
        int Fact = 1;
        for (int i = num; i >= 1; i--) {
            System.out.print(i+ " * ");
            Fact = Fact * i;
        }

        return Fact;
    }
}