
abstract class shape
{
    double pi=3.14;
    abstract void area();
    void display()
    {
        System.out.println("NON_ABSTRACT METHOD OF CLASS SHAPE");
    }
}
 class rectangle extends shape {
     int l, b;

     rectangle(int x, int y) {
         l = x;
         b = y;
     }

     void area() {
         System.out.println("\n area of rectangle");
         System.out.println("length=" + l);
         System.out.println("breadth=" + b);
         System.out.println("Area=" + (l * b));
     }
 }
 class circle extends shape{
    double r;
    circle(double x)
    {
        r=x;
    }
    void area()
    {
        System.out.println("\n area of circle");
        System.out.println("radius="+r);
        System.out.println("area="+(pi*r*r));
    }
 }
public class AbstClass {
    public static void main(String[] args) {
        shape s;
        rectangle r=new rectangle(10,5);
        s=r;
        s.area();
        circle c=new circle(2.5);
        c.area();
    }
}
