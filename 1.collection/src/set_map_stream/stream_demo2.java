package set_map_stream;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Stream;

public class stream_demo2 {

    public static void main(String[] args) {
    //掌握stream流中间方法，掌握其步骤，对流上数据进行处理
        List<String> list=new ArrayList<>();
        list.add("张三");
        list.add("承太郎");
        list.add("迪奥");
        list.add("周杰伦");
        list.add("卡Q因");
        list.add("张三");
        list.add("张三丰");

        //1.过滤方法
        list.stream().filter(name->name.startsWith("张")).forEach(System.out::println);

        //2.排序方法
        List<Double> list1=new ArrayList<>();
        list1.add(9.7);
        list1.add(9.7);
        list1.add(9.6);
        list1.add(213.5);
        list1.add(32.4);
        list1.add(9.3);
        list1.add(10.2);
        list1.stream().sorted().forEach(System.out::println);//默认为升序
        System.out.println("=== 2. 降序排序 ===");
        list1.stream().sorted((a,b)->b.compareTo(a)).forEach(System.out::println);//降序
        System.out.println("=== 3. 只要前2名 ===");
        //只要前两名
        list1.stream().sorted((a,b)->b.compareTo(a)).limit(2).forEach(System.out::println);
        System.out.println("=== 4. 跳过前两名 ===");
        //跳过前两名
        list1.stream().sorted((a,b)->b.compareTo(a)).skip(2).forEach(System.out::println);
        //去重
        System.out.println("=== 5. 去重 ===");
        list.stream().distinct().forEach(System.out::println);
        //如果希望自定义对象能够去重复,需要重写对象的equals和hashCode方法

        //映射/加工方法，把流上原来的数据拿出来变为新数据又放到流上去
        System.out.println("=== 6. 映射/加工方法，把流上原来的数据拿出来变为新数据又放到流上去 ===");
        list.stream().map(name->"加10分"+(name+10)).forEach(System.out::println);

        //合并流
        System.out.println("=== 7. 合并流 ===");
        List<String> list2=new ArrayList<>();
        list2.add("张三");
        List<Integer> list3=new ArrayList<>();
        list3.add(1);
        list3.add(2);

        Stream<Object> stream = Stream.concat(list.stream(), list3.stream());

    }
}
