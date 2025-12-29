import java.util.Scanner;

/**
 * Write a description of class q6 here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class q6
{
public static void main (String[] args){
    Scanner input =new Scanner(System.in);
       System.out.println("Enter the market price of the item");
       float p= input.nextFloat();
       System.out.println("Enter the category A/B/C/D ");
       char c=input.next().charAt(0);
       float sp=0;
       if(c=='A'){
           sp=p-(p*0.6f);
           System.out.println("selling price is" +sp);
        }
        else if (c=='B'){
            sp=p-(p*0.4f);
        System.out.println("selling price is" + sp);
    }
    else if(c=='c'){
        sp=p-(p*0.2f);
    System.out.println("selling price is" + sp);
}
else if (c=='D'){
    sp=p-(p*0.1f);
System.out.println("selling price is" + sp);
}


}
}

