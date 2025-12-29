import java.util.Scanner;

/**
 * Write a description of class evenodd here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class evenodd
{
public static void main (String[] args){
    Scanner input=new Scanner (System.in);
    System.out.println("Enter number");
    int number=input.nextInt();
    if (number % 2==0){
        System.out.println(number + "is even");
    }
    else{
        System.out.println(number + "is odd");
    }
}  
}