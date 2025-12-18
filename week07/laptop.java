package week07;


/**
 * Write a description of class laptop here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class laptop
{
    String brand;
    int ram;
    int price;
    
    public laptop(String brand, int ram, int price)
    {
        this.brand = brand;
        this.ram = ram;
        this.price = price;
    }
    
    void display()
    {
        System.out.println(brand + "  " + ram + "   " + price);
    }
}