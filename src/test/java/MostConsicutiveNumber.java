package test.java;

import java.util.*;

public class MostConsicutiveNumber {
    public static void main(String[] args) {
        consicutiveNumber();
    }

    private static int consicutiveNumber() {
        List arr = new ArrayList();
        int[] numbers = {1, 1, 12, 2, 2, 3, 3, 4, 4, 5, 5, 6, 6};
        int streaks = 0;
        Set<Integer> set = new LinkedHashSet<>();

        for (int num : numbers) {
            set.add(num);
        }
    if(set==null||set.isEmpty())
        return 0;
        for (int i = 0; i <set.size() ; i++) {
            if (set.contains(i)==set.contains(i-1)){
               streaks++;
            }
            else streaks=1;
        }

        System.out.println(set);
        System.out.println(streaks);
    return streaks;
    }
}
