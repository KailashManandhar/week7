package week07;


/**
 * Write a description of class House here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class House
{
    int house_id;
    String color;
    int number_of_floors;
    String address;
    
    
    String size_check()
    {
        if (number_of_floors > 3 )
        {
            return "big house";
        }
        return "small house";
    }
}