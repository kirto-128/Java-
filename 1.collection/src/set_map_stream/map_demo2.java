package set_map_stream;

import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

public class map_demo2 {

    public static void main(String[] args) {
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
        map.remove("张学友");
        //写一些代码演示常用方法
        System.out.println(map.get("周杰伦"));
        System.out.println(map.containsKey("张学友"));
        System.out.println(map.containsValue(34));
        System.out.println(map.size());
        System.out.println(map.isEmpty());
        System.out.println(map.keySet());
        System.out.println(map.values());
        System.out.println(map.entrySet());
        for (Map.Entry<String, Integer> entry : map.entrySet()) {
            System.out.println(entry.getKey()+"--"+entry.getValue());
        }
        for (String key : map.keySet()) {
            System.out.println(key+"--"+map.get(key));
        }
        for (Integer value : map.values()) {
            System.out.println(value);
        }
        for (Map.Entry<String, Integer> entry : map.entrySet()) {
            System.out.println(entry.getKey()+"--"+entry.getValue());
        }
        map.clear();
        System.out.println(map.isEmpty());
        System.out.println(map);
        map.put("吉良吉影",34);

        //将所有的键放在Set集合中
        Set<String> keys = map.keySet();
        for (String key : keys) {
            System.out.println(key);
        }
        //将所有的值放在Collection集合中
        Collection<Integer> values = map.values();
        for (Integer value : values) {
            System.out.println(value);
        }

    }
}
