package workshop;


/**
 * Write a description of class week8 here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class main
{
    public static void main (string[] args){
        display calc=new display();
        //instance void,non parameterised
        calc displayInfo();
        calc.add(10,20);         //actual parameters
        
        int fixNum=calc.getFixedNumber();
        
        System.out.println("The Fixed Number is" +fixNum);
        Systenm.out .println("the multiple number"+calc.multiply(10,20));
        
        
        //invocation of static method-- use classNum
        int sqr=display.square(10);
        System .out.println("The square is"+sqr);
        
    
    }
}
        
        
    


