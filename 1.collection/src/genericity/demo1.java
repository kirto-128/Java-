package genericity;

import java.util.ArrayList;

public class demo1 {

    public static void main()
    //认识泛型
    {
        ArrayList<String> list=new ArrayList<String>();//泛型在编译阶段约束所能操作的数据类型，并自动进行检查的能力
        list.add("hello");
        list.add("world");
        list.add("java");
//        list.add(23);
//        list.add(true);

        for(int i=0;i<list.size();i++)
        {
            Object s=list.get(i);
            //数据转型处理

            System.out.println(s);
        }
    }

}
