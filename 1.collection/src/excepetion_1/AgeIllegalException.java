package excepetion_1;

/*
    自定义编译时异常
    1.需要继承Exception类
    2.重写构造方法
    3.抛出异常

 */
public class AgeIllegalException extends  Exception{
    public AgeIllegalException(String message) {
        super(message);
    }

}
