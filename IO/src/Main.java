//TIP 要<b>运行</b>代码，请按 <shortcut actionId="Run"/> 或
// 点击装订区域中的 <icon src="AllIcons.Actions.Execute"/> 图标。
public  void main() {
    //递归解决猴子吃桃问题

    int n=1;
    System.out.println(f(n));







}
int f(int n)
{
    if(n==10)
    {
        return 1;
    }
    else
    {
        return (f(n+1)+1)*2;
    }
}
