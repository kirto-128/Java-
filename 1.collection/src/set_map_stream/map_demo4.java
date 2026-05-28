package set_map_stream;

import java.util.*;

public class map_demo4 {
    public static void main(String[] args) {
    //完成map集合投票统计
        calc();

    }

    private static void calc() {
    //将数据拿到程序中
        List< String> scenery=new ArrayList<>();
        String name[]={"木叶村","砂隐村","雾隐村","雷隐村"};
        Random index=new Random();
        for(int i=0;i<80;i++)
        {
            int goal=index.nextInt(name.length);
            scenery.add(name[goal]);
        }
        System.out.println(scenery);
    //2.统计每个景点被访问的次数
    //最终结果是一个键值对形式，定义Map集合统计结果
        Map<String,Integer> map=new HashMap<>();
    //3.遍历集合，获取每个景点名称
        for(String s:scenery)
        {
            //判断当前景点名称是否已经存在,如果不存在说明第一次出现，如果存在说明之前统计过
            if(map.containsKey(s))//这个景点之前出现过，值+1
            {
                Integer value = map.get(s);//取出这个景点对应的值
                map.put(s,value+1);//存入
            }
            else//这个景点第一次出现，存入景点=1
            {
                map.put(s,1);
            }
        }
        map.forEach((key,value)->{System.out.println(key+"--->"+value);});



    }
}
