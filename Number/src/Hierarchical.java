

class  A{
    public void display_A(){
        System.out.println("I AM A METHOD FROM CLASS A");
    }

}
 class B extends A{
    public void display_B()
    {
        System.out.println("I AM A METHOD FROM CLASS B");
    }
}
 class C extends A
{
    public void display_C()
    {
        System.out.println("I AM A METHOD FROM CLASS C");
    }
}
class D extends A
        {
           public void display_D()
           {
               System.out.println("I AM A METHOD FROM CLASS D");
           }
        }
public class Hierarchical {
    public static void main(String[] args) {
        B obj_B=new B();
        obj_B.display_A();
        obj_B.display_B();
        C obj_C=new C ();
        obj_C.display_C();
        obj_C.display_A();
        D obj_D=new D();
        obj_D.display_D();
        obj_D.display_A();

    }
}
