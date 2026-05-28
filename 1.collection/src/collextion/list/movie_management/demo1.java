package collextion.list.movie_management;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;

public class demo1 {
//集合的遍历
    public static void main(String[] args)
    {
        //遍历方式
        //1.迭代器遍历
        Collection<String> c=new ArrayList<>();
        c.add("承太郎");
        c.add("迪奥");
        c.add("乔瑟夫乔斯达");
        c.add("乔纳森乔斯达");
        c.add("空调徐伦");
        c.add("东方仗助");

        System.out.println(c);//[承太郎, 迪奥, 乔瑟夫乔斯达, 乔纳森乔斯达, 空调徐伦, 东方仗助]
//                                it

        //1.得到这个集合的迭代器对象
        Iterator<String> it=c.iterator();
        System.out.println(it.next());
        System.out.println(it.next());
        System.out.println(it.next());
        System.out.println(it.next());
        System.out.println(it.next());
        //2.使用一个while循环
        while(it.hasNext())
        {
            String name= it.next();
            System.out.println(name);
        }





    }


}
