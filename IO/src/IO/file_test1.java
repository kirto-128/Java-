package IO;

import java.awt.Desktop;
import java.io.File;
import java.io.IOException;

public class file_test1 {

    public static void main(String[] args)  {
    //完成文件搜索，找出D盘某文件位置
    try {
        File file = new File("D:\\");
        findFile(file, "羞辱 (2).jpg");
    } catch (IOException e) {
        e.printStackTrace();
    }
    }

    public static void findFile(File file, String name) throws IOException {
        if (!file.exists() || file.isFile()) return;  // 不是目录就跳过

        File[] files = file.listFiles();//获取该目录下的所有文件
        if (files == null) return;  // 没权限访问，直接跳过

        for (File f : files) {
            if (f.isFile()) {
                if (f.getName().equalsIgnoreCase(name)) {  // 忽略大小写更实用
                    System.out.println("找到了: " + f.getAbsolutePath());
                    Desktop.getDesktop().open(f);

                }
            } else {
                findFile(f, name);//递归
            }
        }
    }

}
