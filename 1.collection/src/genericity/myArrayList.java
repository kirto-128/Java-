package genericity;

import java.util.ArrayList;

public class myArrayList<E> {

    private ArrayList l=new ArrayList();

    public boolean add(E e)
    {
        l.add(e);
        return true;
    }

    public boolean remove(E e)
    {
        l.remove(e);
        return true;
    }

    public String toString()
    {
        return l.toString();
    }


}
