package IO;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

public class file_copy_demo {

    public static void main(String[] args) throws Exception {
    //使用字节流完成对文件的复制
    //源地址D:\Admire\resource_photos\羞辱 (16).jpg
    //目标地址D:\Admire\副本\羞辱 (16).jpg
        //复制过去需要写文件名
        copyFile("D:\\Admire\\resource_photos\\羞辱 (16).jpg","D:\\Admire\\副本\\羞辱 (16).jpg");
        //创建源



    }

    private static void copyFile(String src, String dst) throws IOException {
        try (FileInputStream  fis = new FileInputStream(src);
             FileOutputStream fos = new FileOutputStream(dst)) {

            byte[] buf = new byte[8192];
            int len;
            while ((len = fis.read(buf)) != -1) {
                fos.write(buf, 0, len);
            }
        }
        System.out.println("复制完成");
    }

    }




