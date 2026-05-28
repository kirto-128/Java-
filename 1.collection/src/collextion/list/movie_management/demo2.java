package collextion.list.movie_management;

import java.util.ArrayList;
import java.util.Collection;

public class demo2 {
    //for循环遍历
    public static void main(String[] args){
        Collection<String> c=new ArrayList<>();
        c.add("张三");
        c.add("李四");
        c.add("王五");
        for(String s:c){//遍历集合
            System.out.print(s+" ");
        }

        String[] arr={"张三","李四","王五"};
        for(String s:arr){//遍历数组
            System.out.println(s);
        }
    }
}
