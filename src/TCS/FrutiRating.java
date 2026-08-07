package TCS;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class FrutiRating {
    public static void main(String[] args) {
        Map<String, List<Integer>>ratingList=new HashMap<>();


        addFruit(ratingList,"Banan",5);
        addFruit(ratingList,"Guawa",4);
        addFruit(ratingList,"PomoGranate",4);
        addFruit(ratingList,"Leechi",1);
        addFruit(ratingList,"Apple",3);
        addFruit(ratingList,"Leechi",3);
        addFruit(ratingList,"awokado",2);
       addFruit(ratingList,"Apple",5);

        System.out.println(ratingList);
    }

    private static void addFruit(Map<String, List<Integer>> ratingList, String fruit, int rating) {
        ratingList.computeIfAbsent(fruit,k->new ArrayList<>()).add(rating);

    }
}
