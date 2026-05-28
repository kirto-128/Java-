package set_map_stream;

import java.util.HashSet;
import java.util.Set;

public class set_demo2 {
    public static void main(String[] args) {
        Students s1 = new Students("张三", 20, "北京市朝阳区", "13800138000");
        Students s2 = new Students("李四", 22, "上海市浦东新区", "13900139000");
        Students s3 = new Students("张三", 20, "北京市朝阳区", "13800138000");
        Students s4 = new Students("赵六", 21, "深圳市南山区", "13600136000");





        //1.创建集合对象
        Set<Students> set=new HashSet<>();
        //2.添加元素
        set.add(s1);
        set.add(s2);
        set.add(s3);
        set.add(s4);
        //想去重，需要重写equals()和hashCode()方法
        System.out.println(set);

    }
}
