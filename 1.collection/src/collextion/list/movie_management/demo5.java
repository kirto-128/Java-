package collextion.list.movie_management;

public class demo5 {

    public static void main(String[] args) {
    //1.创建电影对象:定义电影类
    //2.创建一个电影操作对象，专门负责对象电影数据进行业务处理(上架、下架、查询、修改、删除)
    Movie_service movieService=new Movie_service();
    movieService.start();


    }

}
