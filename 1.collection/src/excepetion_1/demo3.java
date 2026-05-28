package excepetion_1;

public class demo3 {

    public static void main(String[] args) {
    //自定义异常
    System.out.println("=== 开始执行 ===");
    try {
        checkAge(0);
        System.out.println("年龄合法");
    }catch (AgeIllegalException e)
        {
            System.out.println("=== 捕获到异常 ===");
            e.printStackTrace();
            //System.out.println("异常信息：" + e.getMessage());
        }
    //只要年龄小于1或者大于200岁就是一个年龄非法异常
    }
//自定义编译型异常
    public static void checkAge(int age) throws AgeIllegalException{
        if(age<1||age>200)
        {
            throw new AgeIllegalException("年龄非法，不能小于1或者大于200");
        }else {
            System.out.println("年龄合法");
            System.out.println("年龄为："+age);
        }
    }


}
