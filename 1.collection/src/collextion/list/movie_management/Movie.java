package collextion.list.movie_management;


import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

@lombok.Data
@AllArgsConstructor
@NoArgsConstructor
public class Movie {
    private String name;
    private double score;
    private String actor;
    private String director;
    private String type;
    private String country;
    private String time;
    private String language;

}
