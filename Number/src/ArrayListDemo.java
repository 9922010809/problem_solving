import java.util.*;

public class ArrayListDemo {
    public static void main(String[] args) {
        ArrayList arraylist=new ArrayList();
        arraylist.add("item 3");
        arraylist.add("item 4");
        arraylist.add("item 5");
        arraylist.add("item 6");
        arraylist.add("item 0");
        arraylist.add("item 2");
        arraylist.add(1,"item 1");
        System.out.println("\n using the add method");
        System.out.println(arraylist);
        arraylist.remove("item 5");
        System.out.println(arraylist);
        System.out.println("\n using the iterator interface");
        String s;
        Iterator e= arraylist.iterator();
        while(e.hasNext())
        {
            s=(String)e.next();
            System.out.println(s);
        }
    }
}
