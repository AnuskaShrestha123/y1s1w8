package workshop;


/**
 * Write a description of class laptop here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class laptop
{
    String brand;
    int RAM;
    int price;

    public laptop(String b, int R,int p)
    {
        this.brand=b;
        this.RAM=R;
        this.price=p;
    }
    void laptop(){
        if(RAM>8){
        System.out.print("\nBrand:"+brand+"\nRAM:"+RAM+"GB\nPrice:"+price);
    }
    }
    
}
    