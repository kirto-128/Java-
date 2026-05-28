package excepetion_1;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.InputStream;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

public class demo4 {

    public static void main(String[] args) {
    //目标:掌握异常处理方法，底层异常都抛出去给最外层调用者，最外层捕获异常，记录异常，响应合适信息给用户观看
        System.out.println("=== 启动程序 ===");
        try {
            main2();
            System.out.println("程序正常结束");
        } catch (ParseException e) {
            System.out.println("=== 捕获到异常 ===");
            e.printStackTrace();  // 这会打印异常堆栈信息
            System.out.println("异常信息：" + e.getMessage());
        }catch(FileNotFoundException  e)
        {
            e.printStackTrace();
            System.out.println("异常信息：" + e.getMessage());
        }

        System.out.println("=== 程序正常结束 ===");
    }



    public static void main2() throws ParseException, FileNotFoundException {
        System.out.println(">>> main2 开始执行");
        String str = "2026-05-24 21:07:00";
        // 格式必须与字符串完全匹配
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy/MM-dd HH:mm:ss");
        Date date = sdf.parse(str);  // 这里可能抛出 ParseException
        System.out.println("解析结果：" + date);
        System.out.println(">>> main2 执行结束");

        InputStream in = new FileInputStream("D:/test.txt");



    }
}
