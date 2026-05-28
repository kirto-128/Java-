package genericity.demo5;

import java.util.ArrayList;

public class demo5 {

    public static void main(String[] args) {
    //泛型和集合都不支持基本类型，只支持对象类型(引用数据类型)

//        ArrayList<int> list2=new ArrayList<>();
    //泛型在编译后会被擦除,所有类型会恢复称Object,Object只能指向引用数据类型
//手工包装
    Integer it=Integer.valueOf(10);//将基本数据类型变成包装类对象
    Integer it2=Integer.valueOf(10);
    System.out.println(it==it2);
//自动包装
     Integer it3=10;
     Integer it4=10;
     System.out.println(it3==it4);
//自动拆箱
     int i=it3;
     System.out.println(i);


        ArrayList<Integer> list=new ArrayList<>();
        list.add(10);//这里是自动装箱，底层会调用Integer.valueOf(10)
        list.add(20);

        int i1=list.get(0);//将对象自动拆分为基本数据类型

        //包装类
        //1.将基本数据类型转为字符串
        int j=23;
        String s=j+"111";
        System.out.println(s);

        //2.将字符串转为基本数据类型

        String s1="23";
       // int i2=Integer.parseInt(s1);//将字符串转为基本数据类型
        int i3=Integer.valueOf(s1);
        System.out.println(i3+1);

    }
}
