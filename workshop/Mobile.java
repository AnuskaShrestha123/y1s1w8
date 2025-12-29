package workshop;


/**
 * Write a description of class Mobile here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Mobile
{
    String brand;
    int price;
    
    public Mobile(String brand,int price){
        this.brand=brand;
        this.price=price;
    }
    
    void isAffordable(){
        if (price<30000){
            System.out.println("Brandname"+brand);
            System.out.println("less than 30000"+price);
        }

    }
}