package collextion.list.movie_management;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

public class demo4 {

    public static  void main(String[] args) {
    List<String> list=new ArrayList<>();
    LinkedList<String> list1=new LinkedList<>();


    //用链表做队列
    //入队
        list1.addLast("承太郎");
     list1.addLast("春树");
     list1.addLast("小林");
     list1.addLast("迪奥");
     System.out.println(list1.getFirst());

     //出队
     System.out.println(list1.removeFirst());
     System.out.println(list1.removeFirst());
     System.out.println(list1);



    }
}
