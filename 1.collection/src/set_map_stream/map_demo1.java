package set_map_stream;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;

public class map_demo1 {

    public static void main(String[] args) {
    //认识map集合的特点
        //1.创建一个Hashmap集合  无序、不重复、无索引
        Map<String,Integer> map=new HashMap<>();//classic
        map.put("吉良吉影",34);//键值可以为null,值不做要求
        map.put("张学友",35);
        map.put("周杰伦",36);
        map.put("王宝强",37);
        map.put("承太郎",38);
        map.put("迪奥",39);
        map.put("乔瑟夫乔斯达",40);
        map.put("乔纳森乔斯达",41);
        map.put("空调徐伦",42);
        map.put("东方仗助",43);
        map.put("周杰伦",1221);
        System.out.println(map);
        //Linkedmap有序、可重复、无索引
        Map<String,Integer> map1=new LinkedHashMap<>();
        map1.put("吉良吉影",34);
        map1.put("张学友",35);
        map1.put("周杰伦",36);

        System.out.println(map1);
    }
}
