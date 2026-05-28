package IO;

import java.io.File;
import java.io.IOException;

public class file_io {

    public static void main(String[] args) {
    //掌握file创建文件，搞清楚其提供的对文件进行操作的方法
        java.io.File f=new java.io.File("C:\\Users\\34585\\Downloads\\photo_6122686944190860676_y.jpg");
        System.out.println(f.length());//字节个数
        System.out.println(f.getName());//文件名
        System.out.println(f.getAbsolutePath());//绝对路径
        System.out.println(f.isFile());//判断是否是文件
        System.out.println(f.isDirectory());//判断是否是目录

        //可以使用相对路径定位文件对象
        //默认是到你的idea工程下直接寻找文件的，如果找不到，会报错
        File f1=new File("IO/src/text.txt");
        System.out.println(f1.length());

        //创建文件不存在的文件路径
        File f2=new File("D:\\configure package\\strength\\IO\\src\\text2.txt");
        System.out.println(f2.exists());
        try {
            System.out.println(f2.createNewFile());
        } catch (IOException e) {
            e.printStackTrace();
        }

        //可以获取某个文件夹下的所有一级文件
        File f3=new File("D:\\Admire\\resource_photos");
        String[] names = f3.list();//获取文件名
        for (String name : names) {
            System.out.println(name);//获取该文件下一级目录中所有文件名
        }

        File[] files=f3.listFiles();
        for (File file : files) {
            System.out.println(file.getAbsolutePath());
        }
    }
}
