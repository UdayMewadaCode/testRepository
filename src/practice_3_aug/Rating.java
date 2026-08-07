package practice_3_aug;

import java.util.*;

public class Rating {
    public static void main(String[] args) {
        Map<Integer, List<String>>map=new HashMap<>();

        addRatingMovies(map,"SPRIDER_MAN",5);
        addRatingMovies(map,"ODEESSY",5);
        addRatingMovies(map,"HOUSE+OF_DRAOGN",4);
        addRatingMovies(map,"THE_LAST_AIRBINDER",4);
        addRatingMovies(map,"PEDDI",3);
        addRatingMovies(map,"PREETAM_PATRO",3);
       map.entrySet().stream().sorted(Map.Entry.comparingByKey(Comparator.reverseOrder())).forEach(System.out::println);

    }

    private static void addRatingMovies(Map<Integer, List<String>> map, String movie, int rating) {
        map.computeIfAbsent(rating,k->new ArrayList<>()).add(movie);

    }
}
