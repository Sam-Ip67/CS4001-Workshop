import java.util.*;

/**
 * Write a description of class AushadhiPasal here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class AushadhiPasal
{
    public static void main (String args[]){
    String name;
    String medicineName;
    int price;
    int dose;
    int stock;
    Scanner sc=new Scanner(System.in);
    System.out.println("Enter your name:");
    name=sc.nextLine();
    System.out.println("Enter your desired Medicine");
    medicineName=sc.nextLine();
    System.out.println("Enter the Price:");
    price=sc.nextInt();
    System.out.println("Enter your dose:");
    dose=sc.nextInt();
    
    if(dose>500){
        System.out.print("Sorry this medicine cannot be prescribed");
    }
    else{
        System.out.println("the prescription is ready");
        System.out.println("full name:"+name);
        System.out.println("Medicine name"+medicineName);
        System.out.println("Your price"+price);
        System.out.println("Your dose"+dose);
    }
    }
}