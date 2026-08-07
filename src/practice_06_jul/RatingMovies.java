package practice_06_jul;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class RatingMovies {
    public static void main(String[] args) {
        Map<Integer, List<String>>rating= new HashMap<>();

        ratingList(rating,"MOVIE_A",2);
        ratingList(rating,"MOVIE_B",4);
        ratingList(rating,"MOVIE_C",3);
        ratingList(rating,"MOVIE_D",5);
        ratingList(rating,"MOVIE_E",4);
        ratingList(rating,"MOVIE_F",5);

        rating.forEach((key,value)->{
            System.out.println(key+":"+value);
        });
    }


    private static void ratingList(Map<Integer, List<String>> rating, String movie, int i) {
         rating.computeIfAbsent(i,k->new ArrayList<>()).add(movie);

    }
}
