import java.io.*;
class Student1
{
    int rollno;
    int marks1;
    int marks2;
    int total;
    Student1 ( int roll_no,int m1,int m2)
    {
        rollno = roll_no;
        marks1 = m1;
        marks2 = m2;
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

class ParametrizedConstructor
{
    public static void main(String []args)
    {
        int total1,total2,grandtotal;
        Student1 student1 = new Student1(1,50,80);
        Student1 student2 = new Student1(2,40,60);
        total1 = student1.Total();
        total2 = student2.Total();
        grandtotal = total1 + total2;
        student1.displayResult();
        student2.displayResult();
        System.out.println("Grand Total is " + grandtotal);
    }
}