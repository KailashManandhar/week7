package week07;


/**
 * Write a description of class Main here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Main
{
    public static void main(String[] args)
    {
        Student s = new Student();
        
        s.collegeId = "np01ch4";
        s.age = 19;
        s.name = "kailash";
        System.out.println(s.collegeId + s.age + s.name);
        Student s2 = new Student();
        s2.collegeId = "np02ch4";
        s2.age = 20;
        s.name = "hari";
        s.study();
        
        Student s3 = new Student();
        s3.name = "kallu";
        s3.age = 10000;
        s3.collegeId = "np03ch4";
        
        House h = new House();
        String house_size = h.size_check();
        book b1= new book();
        book b2 = new book();
        b1.author = "laxmi prasad devkota";
        b1.price = 1000;
        b1.title = "munamadan";
        System.out.println(b1.author + "  " + b1.title + "   " + b1.price); 
        
        
        rectangle r1 = new rectangle();
        rectangle r2 = new rectangle();
        
        r1.length = 10;
        r2.length = 11;
        r1.breath = 20;
        r2.breath = 21;
        System.out.println(r1.length);
        System.out.println(r2.length);
        System.out.println(r1.breath);
        System.out.println(r2.breath);
        
        r1.area();
        r2.area();
        
        employee e1 = new employee();
        e1.id = 1;
        e1.name = "ram";
        e1.salary = 10000;
        System.out.println(e1.id + " " + e1.name + " " + e1.salary);
        
        employee e2 = new employee();
        e2.id = 2;
        e2.name = "rameshwor";
        e2.salary = 100000;
        System.out.println(e2.id + " " + e2.name + " " + e2.salary);
        
        employee e3 = new employee();
        e3.id = 3;
        e3.name = "hari";
        e3.salary = 110000;
        System.out.println(e3.id + " " + e3.name + " " + e3.salary);
        
        if ( e1.salary > e2.salary && e1.salary > e3.salary)
        {
            e1.display_details();
        }
        else if ( e2.salary > e1.salary && e2.salary > e3.salary)
        {
            e2.display_details();
        }
        else
        {
            e3.display_details();
        }
        
        laptop l1 = new laptop("asus",8,1450000);
        laptop l2 = new laptop("hp", 16, 5000000);
        laptop l3 = new laptop("apple", 32, 5000);
        
        laptop[] l = {l1, l2, l3};
        for ( int i = 0; i < l.length ; i++)
        {
            if (l[i].ram > 8)
            {
                l[i].display();
            }
        }
        
        mobile m1 = new mobile("apple", 1000000);
        mobile m2 = new mobile("nokia", 5000);
        
        m1.isAffordable();
        m2.isAffordable();
        
        result re1 = new result(50,65,25);
        result re2 = new result(66, 54, 30);
        
        re1.display();
        re2.display();
        
        bankAccount ba1 = new bankAccount("ram", 0000001, 10000);
        bankAccount ba2 = new bankAccount("hari",0000002, 20000);
        ba1.deposit(50000);
        ba2.withdraw(300000);
        ba2.withdraw(10000);
        ba1.withdraw(2000);
        ba1.display();
        ba2.display();
        
        
    }
}