package collextion.list.movie_management;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.Scanner;

public class Movie_service {

    //2.准备一个集合容器存放电影
    private static ArrayList<Movie> movies = new ArrayList<>();

    static {
        movies.add(new Movie("肖申克的救赎", 9.7, "蒂姆·罗宾斯", "弗兰克·德拉邦特", "剧情", "美国", "142分钟", "英语"));
        movies.add(new Movie("霸王别姬", 9.6, "张国荣", "陈凯歌", "剧情", "中国", "171分钟", "普通话"));
        movies.add(new Movie("阿甘正传", 9.5, "汤姆·汉克斯", "罗伯特·泽米吉斯", "剧情", "美国", "142分钟", "英语"));
        movies.add(new Movie("泰坦尼克号", 9.4, "莱昂纳多", "詹姆斯·卡梅隆", "爱情", "美国", "194分钟", "英语"));
        movies.add(new Movie("千与千寻", 9.4, "柊瑠美", "宫崎骏", "动画", "日本", "125分钟", "日语"));
    }

    Scanner sc = new Scanner(System.in);
        public void start()
        {
        while (true) {
        //1.准备操作对象
        System.out.println("欢迎来到电影管理系统");
        System.out.println("1. 上架电影");
        System.out.println("2. 下架电影");
        System.out.println("3. 查询电影");
        System.out.println("4. 修改电影");
        System.out.println("5. 查看所有电影");
        System.out.println("6. 删除某位明星电影");
        System.out.println("7. 退出系统");
        System.out.println("请输入你的选择:");
        int choice = sc.nextInt();
        switch (choice) {
            case 1:
                System.out.println("上架电影");
                addMovie();
                break;
            case 2:
                System.out.println("下架电影");
                deleateMovie();
                break;
            case 3:
                System.out.println("查询电影");
                Query_movie();

                break;
            case 4:
                System.out.println("修改电影");
                Alter_movie();

                break;
            case 5:
                System.out.println("查看所有电影");
                show_movies();

                break;
            case 6:
                System.out.println("删除某位演员所有的电影");
                delete_actor_movie();

                break;
            case 7:
                System.out.println("退出系统");
                return;
            default:
                System.out.println("输入错误");


        }
        }
    }

    private void show_movies() {
        if (movies.isEmpty()) {
            System.out.println("暂无电影数据");
            return;
        }
        System.out.println("共 " + movies.size() + " 部电影：");
        for (Movie movie : movies) {
            printMovieInfo(movie);
        }
    }

    private void printMovieInfo(Movie m) {
        System.out.println("----------------------------------------");
        System.out.println("电影名称：" + m.getName());
        System.out.println("评分：" + m.getScore());
        System.out.println("主演：" + m.getActor());
        System.out.println("导演：" + m.getDirector());
        System.out.println("类型：" + m.getType());
        System.out.println("国家：" + m.getCountry());
        System.out.println("时长：" + m.getTime());
        System.out.println("语言：" + m.getLanguage());
    }

    private void delete_actor_movie() {
        System.out.println("请输入要删除的演员名称:");//并发式异常
        String name = sc.next();
        Iterator<Movie> it = movies.iterator();
        while (it.hasNext()) {
            Movie movie = it.next();
            if (movie.getActor().contains(name)) {
                it.remove();
                System.out.println("删除成功");
            }
        }
    }

    private void Alter_movie() {
        System.out.println("请输入电影名称:");
        String name = sc.next();
        boolean found = false;
        for (Movie movie : movies) {
            if (movie.getName().equals(name)) {
                System.out.println("请输入修改后的电影信息:");
                System.out.println("请输入电影名称:");
                movie.setName(sc.next());
                System.out.println("请输入电影评分:");
                movie.setScore(sc.nextDouble());
                System.out.println("请输入主演:");
                movie.setActor(sc.next());
                System.out.println("请输入导演:");
                movie.setDirector(sc.next());
                System.out.println("请输入电影类型:");
                movie.setType(sc.next());
                System.out.println("请输入电影国家:");
                movie.setCountry(sc.next());
                System.out.println("请输入电影时长:");
                movie.setTime(sc.next());
                System.out.println("请输入电影语言:");
                movie.setLanguage(sc.next());
                found = true;
                break;
            }
        }
        System.out.println(found ? "修改成功" : "没有此电影");
    }

    private void deleateMovie() {
        System.out.println("请输入电影名称:");

        String name = sc.next();
        Movie movie = queryMovie(name);
        if (movie != null) {
            movies.remove(movie);
            System.out.println("删除成功");
        }
        else {
            System.out.println("没有此电影");
        }

        }

    private void Query_movie() {
        System.out.println("请输入电影名称:");
        String name = sc.next();
        Movie movie = queryMovie(name);
        if (movie != null) {
            printMovieInfo(movie);
        }
        else {
            System.out.println("没有此电影");
        }

    }

    //根据电影名称查询电影对象返回
    public Movie queryMovie(String name) {
    for (Movie movie : movies) {
        if (movie.getName().equals(name)) {
            return movie;
        }
    }
    return null;
}






    private void addMovie() {
    //1.每点击一次上架电影，就创建一个电影对象
    //2.每部电影是一个电影对象
    //创建电影对象，封装电影信息
    Movie movie=new Movie();
    //给电影对象注入数据
    System.out.println("请输入电影名称:");
        movie.setName(sc.next());
    System.out.println("请输入电影评分:");
        movie.setScore(sc.nextDouble());
    System.out.println("请输入电影主演:");
        movie.setActor(sc.next());
    System.out.println("请输入电影导演:");
        movie.setDirector(sc.next());
    System.out.println("请输入电影类型:");
        movie.setType(sc.next());
    System.out.println("请输入电影国家:");
        movie.setCountry(sc.next());
    System.out.println("请输入电影时长:");
        movie.setTime(sc.next());
    System.out.println("请输入电影语言:");
        movie.setLanguage(sc.next());

    //把电影放入集合中
    movies.add(movie);
    System.out.println("添加成功");

        }
}
