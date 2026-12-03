import java.util.Scanner;
public class StudentInfo{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter student name:");
        String name=sc.next();
        System.out.println("Enter age of student");
        int age=sc.nextInt();
        System.out.println("Enter roll no of student");
        int roll_no=sc.nextInt();
        System.out.println("Enter marks of three subject\n 1.Maths\n2.Hindi\n3.English");
        int Maths=sc.nextInt();
        int Hindi=sc.nextInt();
        int English=sc.nextInt();
        System.out.println("Student name: "+name);
        System.out.println("Age: "+age);
        System.out.println("Roll no: "+roll_no);
        System.out.println("Marks: "+ (Maths+Hindi+English));
        System.out.println("Average: "+(Maths+English+Hindi)/3);
    }
}