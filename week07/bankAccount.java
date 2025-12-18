package week07;


/**
 * Write a description of class bank here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class bankAccount
{
    String name;
    int acc_number;
    int balance;
    
    public bankAccount(String name, int number, int balance)
    {
        this.name = name;
        this.acc_number = number;
        this.balance = balance;
    }
    
    void deposit( int amount )
    {
        balance += amount;
    }
    
    void withdraw( int amount )
    {
        if (balance < amount )
        {
            System.out.println("you ain't that rich");
            return;
        }
        balance -= amount;
    }
    
    void display()
    {
        System.out.println("current_balance: "+balance);
    }
}