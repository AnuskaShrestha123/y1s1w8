import java.util.Scanner;

/**
 * Write a description of class q5 here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class q5
{
public static void main(String[] args){
    Scanner input=new Scanner(System.in);
    int number=input.nextInt();
    if(number%3==0){
        System.out.println(number + "is divided by 3");
        if (number%5==0){
            System.out.println(number + "is also divided by 5");
        }
        else {
            System.out.println(number + "is divided by 3 but not 5");
        }
    }
        
        else if(number%5==0){
            System.out.println(number + "is divided by 5");
        }
        else{
            System.out.println(number + "is not divisible by both 3 and 5");
        }
    }
}
    
    