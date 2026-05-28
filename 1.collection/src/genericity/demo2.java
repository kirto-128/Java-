package genericity;

public class demo2 {

    public static void main(String[] args) {
    //自定义泛型类
    //模拟ArrayList集合自定义泛型类
        myArrayList<String> list=new myArrayList<>();

        list.add("hello");
        list.add("world");
        list.add("java");
        list.add("jkd");
        list.remove("hello");
        System.out.println(list);
    }
}
