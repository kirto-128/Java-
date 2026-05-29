package IO;

import java.io.FileInputStream;
import java.io.InputStream;

public class fileiputstream_demo1 {

    public static void main(String[] args) throws Exception {
        String path = "D:\\configure package\\strength\\IO\\src\\text2.txt";

        // 方式一：逐字节读取（中文会乱码，UTF-8一个中文3字节）
        System.out.println("=== 逐字节读取 ===");
        try (InputStream is = new FileInputStream(path)) {
            int b;
            while ((b = is.read()) != -1) {
                System.out.print((char) b);
            }
        }
        System.out.println();

        // 方式二：字节数组读取（推荐，效率高）
        System.out.println("=== 字节数组读取 ===");
        try (InputStream is = new FileInputStream(path)) {
            byte[] buf = new byte[1024];
            int len;
            while ((len = is.read(buf)) != -1) {
                System.out.print(new String(buf, 0, len));
            }
        }
    }
}
