package genericity.demo4;

public class demo4 {

    public static void main(String[] args) {
    //学会泛型方法，搞清楚作用
    String[] str=new String[]{"hello","world","java"};
    print(str);
    Integer[] ints=new Integer[]{1,2,3,4,5};
    print(ints);
    }

    public static <E> void print(E[] array)//泛型方法
    {
        for(E e:array)
        {
            System.out.println(e);
        }
    }

}
