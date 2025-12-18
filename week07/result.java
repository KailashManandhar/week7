package week07;


/**
 * Write a description of class result here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class result
{
    int eng_marks;
    int nep_marks;
    int math_marks;
    
    public result(int eng_marks, int nep_marks, int math_marks)
    {
        this.eng_marks = eng_marks;
        this.nep_marks = nep_marks;
        this.math_marks = math_marks;
    }
    
    
    int total()
    {
        return eng_marks + nep_marks + math_marks;
    }
    
    int percent()
    {
        return total()/3;
    }
    
    void display()
    {
        System.out.println("total : " + total() + "  percent = "+percent());
    }
}