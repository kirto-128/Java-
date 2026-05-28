package set_map_stream;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;

public class map_demo3 {
    public static void main(String[] args) {
    //掌握map集合的遍历方式
        Map<String,Integer> map=new HashMap<>();
        map.put("吉良吉影",34);
        map.put("张学友",35);
        map.put("周杰伦",36);
        map.put("王宝强",37);
        map.put("承太郎",38);
        map.put("迪奥",39);

        //提取所有map集合的全部键到一个set集合中
        Set<String> keys = map.keySet();

        //遍历set集合，获取每一个键
        for (String key : keys) {
            //通过键获取值
            Integer value = map.get(key);
            System.out.println(key+"--->"+value);
        }
        //利用entrySet集合将map转为set集合,
        for (Map.Entry<String, Integer> entry : map.entrySet()) {
            System.out.println(entry.getKey()+"--"+entry.getValue());
        }
        //直接调用map集合中的foreach方法完成遍历
        map.forEach((key,value)->{System.out.println(key+"--->"+value);});
    }

}
