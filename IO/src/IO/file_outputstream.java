package IO;

import java.io.FileOutputStream;
import java.io.OutputStream;

public class file_outputstream {

    public static void main(String[] args) throws Exception {
    //学会文件字节输出流
        //1.创建文件字节输出流管道与目标文件接通
        OutputStream os = new FileOutputStream("IO/src/text2.txt");

        //2.写入数据
        os.write(97);//写入一个字节数据
        os.write('b');
        //不能写入汉字，汉字需要三个字节

        //写一个字节数组出去
        byte[] bytes = {97,98,99,100,101};
        os.write(bytes);
        os.write("\r\n".getBytes());//换行
        //写字节数组的一部分出去
        os.write(bytes,2,3);
        os.write("\r\n".getBytes());

        os.close();
    }
}
