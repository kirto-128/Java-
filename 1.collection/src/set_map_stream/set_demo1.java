package set_map_stream;

import lombok.Data;

import java.util.*;


@Data

public class set_demo1 {

    public static void main(String[] args) {
    //认识set集合的特点
    //1.创建一个set集合  无序、不重复、无索引
    Set<String> set=new HashSet<>();
    set.add("java");
    set.add("java");
    set.add("java");
    set.add("java");
    set.add("电商");
    set.add("大数据");
    set.add("hadoop");
    set.add("电子");
        System.out.println(set);

        Set<String> set1=new LinkedHashSet<>();//有序、不重复、无索引

        set1.add("java");
        set1.add("java");
        set1.add("java");
        set1.add("java");
        set1.add("电商");
        set1.add("大数据");
        set1.add("hadoop");
        set1.add("电子");

        System.out.println(set1);

        //创建一个treeset集合，排序默认升序、不重复、无索引
        Set<Double> set2=new TreeSet<>();
        set2.add(9.9);
        set2.add(9.8);
        set2.add(9.7);
        set2.add(10.6);
        set2.add(100.5);
        set2.add(100.4);
        System.out.println(set2);


    }
}
