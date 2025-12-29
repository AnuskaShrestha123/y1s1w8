import java.util.Scanner;

/**
 * Write a description of class passfail here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class passfail
{
    public static void main(String[] args){
          Scanner sc=new Scanner (System.in);
          System.out.println("Enter your grade");
          double grades=sc.nextDouble();
          if(grades>=40){
              System.out.println("you have passed");
            }
            else{
                System.out.println("you have failed");
            }
                
        
        }
        
        }
