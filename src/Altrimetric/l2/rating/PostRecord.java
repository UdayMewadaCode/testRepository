package Altrimetric.l2.rating;

import javax.swing.text.html.parser.Entity;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class PostRecord {
    public static void main(String[] args) {
        addPost();
    }

    private static void addPost() {
       // Map<String,Integer>ratingListpostMap=new HashMap<>();
        Map<String , List<Integer>>postMap= new HashMap<>();

        insertRating(postMap,"POST_A",5);
        insertRating(postMap,"POST_B",5);
        insertRating(postMap,"POST_C",2);
        insertRating(postMap,"POST_B",1);
        insertRating(postMap,"POST_D",3);
        insertRating(postMap,"POST_A",2);

  postMap.forEach((key,value)->{
      System.out.println(key+":"+value);
  });
    }

    private static void insertRating(Map<String, List<Integer>> postMap, String postId, int rating) {

        postMap.computeIfAbsent(postId,k->new ArrayList<>()).add(rating);
    }
}
