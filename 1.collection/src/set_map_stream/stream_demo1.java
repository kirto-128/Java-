package set_map_stream;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class stream_demo1 {


    public static void main(String[] args) {
    //认识Stream流，了解它的优势和特定
        List<String> list=new ArrayList<>();
        list.add("张三");
        list.add("张三");
        list.add("承太郎");
        list.add("迪奥");
        list.add("周杰伦");
        list.add("周杰伦");
        list.add("卡Q因");

        //使用Stream流解决姓张的人，名字为两个，存到一个新集合取
        List<String> newList=list.stream().filter(name->name.startsWith("张")).filter(name->name.length()==2).collect(Collectors.toList());
        System.out.println(newList);
    }
}
