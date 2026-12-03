import java.util.*;
public class CalcGrade{
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        System.out.println("Max marks of each subject is 100....");

        System.out.println("Enter marks of maths 0-100");
        int math,chemistry,physic,english,hindi;

        do{

        
        math=sc.nextInt();
        if(math<0 || math>100){
            System.out.println("Invalid marks! Enter again");
        }

        }while( math<0 || math > 100  );




        System.out.println("Enter marks of hindi 0-100");

        do{
       
        hindi=sc.nextInt();
         if(hindi<0 || hindi>100){
            System.out.println("Invalid marks! Enter again");
        }


        }while(hindi<0 || hindi > 100);

        System.out.println("Enter marks of english 0-100");

         do{

        english=sc.nextInt();
        if(english<0 || english>100){
            System.out.println("Invalid marks! Enter again");
        }


        }while(english<0 || english > 100);

        System.out.println("Enter marks of physics 0-100");

      do{

        physic=sc.nextInt();
         if(physic<0 || physic>100){
            System.out.println("Invalid marks! Enter again");
        }

        }while(physic<0 || physic > 100);


        System.out.println("Enter marks of chemistry 0-100");


       

        do{

        chemistry=sc.nextInt();
        if(chemistry<0 || chemistry>100){
            System.out.println("Invalid marks! Enter again");
        }


        }while(chemistry<0 || chemistry > 100);

        int totalMarks=math+english+hindi+physic+chemistry;
        double percentage=(totalMarks*100)/500;

         if(percentage>90){
            System.out.println("Total Marks: "+ totalMarks+"\nPercentage: "+percentage+ " Grade A");
        }else if(percentage>75){
            System.out.println("Total Marks: "+ totalMarks+ "\nPercentage: "+percentage+" Grade B");
        }else if(percentage>60){
            System.out.println("Total Marks: "+ totalMarks +"\nPercentage: "+percentage+" Grade C");
        }else if(percentage>30){
            System.out.println("Total Marks: "+ totalMarks + "\nPercentage: "+percentage+" Grade D");
        }else{
            System.out.println("Total Marks: "+ totalMarks+"\nPercentage: "+percentage+ " Grade E");
        }
    }
}