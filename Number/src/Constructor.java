class Rectangle
{
    int len;
    int bre;
    Rectangle()
    {
        len=5;
        bre=6;
    }
    int area()
    {
        int area=len*bre;
        return area;
    }
}
public class Constructor {
    public static void main(String[] args)
    {
        Rectangle r1=new Rectangle();
        System.out.println("Area of rectangle =" +r1.area());
    }

}
