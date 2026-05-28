package excepetion_1;

import java.util.Scanner;

public class demo6 {

    public static void main(String[] args) {
        //掌握异常处理方案2:捕获异常对象，尝试重新修复
        //接受用户定价
        while (true) {

            try {
                double price = getprice();
                System.out.println("用户定价为：" + price);
                break;
            } catch (Exception e) {
                System.out.println("价格输入错误，请重新输入");
            }

        }
    }

    public static double getprice()
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("请输入用户定价");
        double price=sc.nextDouble();
         return price;



    }


}
