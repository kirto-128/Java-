package excepetion_1;

public class demo2 {
    public static void main(String[] args) {
        try {
            int a=10;
            int b=5;
            div(a,b);
            System.out.println("程序未发生异常，结果为:"+a/b);
        } catch (Exception e) {
            System.out.println("出现了异常");
        }
    }

    public static int div(int a,int b) throws Exception
    {
        if(b==0)
        {
            System.out.println("除数不能为0，出现异常");
            throw new Exception("出现了异常");// 抛出异常
        }

        return a/b;

    }


}
