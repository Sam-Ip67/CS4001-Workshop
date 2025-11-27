import java.util.*;
public class GradeEvaluation
{
    public static void main(String args[]){
        int grade;
        Scanner Scan = new Scanner(System.in);
        System.out.println("Enter your grade:");
        grade=Scan.nextInt();
        if (grade >=40){
            if (grade < 100){
                System.out.println("Wrong Input");
            }
            else{
                System.out.println("Pass");
            }
        }
        else {
            System.out.println("Fail");
        }
    }
}