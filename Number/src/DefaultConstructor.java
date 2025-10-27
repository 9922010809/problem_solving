import java.io.*;
class Student
{
    int rollno;
    int marks1;
    int marks2;
    int total;
    Student()
    {
        rollno = 2;
        marks1 = 30;
        marks2 = 40;
    }
    int Total()
    {
        total = marks1 + marks2;
        return total;
    }
    void displayResult()
    {
        System.out.println("Roll no of student is " + rollno );
        System.out.println("marks1 are " + marks1);
        System.out.println("marks2 are " + marks2);
        System.out.println("total is " + total);
    }
}

public class DefaultConstructor
{
    public static void main(String []args)
    {
        int total1,total2,grandtotal;
        Student student1 = new Student();
        Student student2 = new Student();
        total1 = student1.Total();
        total2 = student2.Total();
        grandtotal = total1 + total2;
        student1.displayResult();
        student2.displayResult();
        System.out.println("Grand Total is " + grandtotal);
    }
}
