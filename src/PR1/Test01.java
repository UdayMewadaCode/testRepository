package PR1;

import java.text.Collator;
import java.util.*;
import java.util.function.Function;

import java.util.stream.Collectors;

public class Test01 {
    public static void main(String[] args) {
        // sortArray();
       // rotateArray();
       // charOccunranceMap();

     //   charOccunranceStream();
      // arrageNonZeroArray();
      //  substring();/
        AnagramGroupe();

    }

    private static void AnagramGroupe() {
        String [] string={"eat", "tea", "tan", "ate", "nat", "bat", "aet"};
        Map<String,List<String>>stringList= new HashMap<>();

        for(String str:string){
            char [] charray=str.toCharArray();
            Arrays.sort(charray);
            String strKey=new String(charray);
            stringList.computeIfAbsent(strKey,k->new ArrayList<>()).add(str);

        }
        System.out.println(stringList);


    }

    private static void substring() {
        String str="abcabccba";
        Set<Character>set=new HashSet<>();
        int left=0;
        int maxLength=0;

        for (int right = 0; right < str.length(); right++) {
            while (set.contains(str.charAt(right))){
                set.remove(str.charAt(left));
            left++;
            }
            set.add(str.charAt(right));
            maxLength =Math.max(maxLength,right-left+1);
        }
        System.out.println(set);
    }

    private static void arrageNonZeroArray() {
        int[] array = {1, 0, 2, 0, 3, 0, 4, 0, 5, 0};
        int count=0;
        for (int i = 0; i <array.length ; i++) {
            if (array[i]!=0){
                array[count]=array[i];
                count++;
            }
        }
        while (count < array.length){
            array[count]=0;
            count++;
        }
        System.out.println(Arrays.toString(array));

    }

    private static void charOccunranceStream() {
        String str="mynmaeisuday";

   Map<Character,Long>map=str.chars().mapToObj(c->(char)c).collect(Collectors.groupingBy(Function.identity(),Collectors.counting()));
    map.forEach((k,v)->{
        System.out.println(k+" :  : "+v);
    });

    }

    private static void charOccunranceMap() {
        String str="udaypal mewada";
        Map<Character,Long>map=new LinkedHashMap<>();

        for (char ch : str.toCharArray()) {
            map.put(ch,map.getOrDefault(ch,0l)+1);
        }
        var result= map.entrySet().stream().filter(entry->entry.getValue()==1).map(Map.Entry::getKey).findFirst();
           System.out.println(result.toString());
    }

    private static void rotateArray() {
        int [] array={1, 2, 3, 4, 5, 6, 7};

        int d=3;
       int n=array.length;
           d=d%n;

        System.out.println("before:  " + Arrays.toString(array));
        rotet(array,0,n-1);

        rotet(array,d,n-1);

        rotet(array,0,n-1);
        System.out.println("Rotated:  " + Arrays.toString(array));
    }

    public static void rotet(int [] array,int start,int end){

        while (start<end){
            int temp=array[start];
            array[start]=array[end];
            array[end]=temp;
            start++;
            end--;
        }
    }

    private static void sortArray() {
        int [] array={5,8,7,6,4,8,2,3,5,4};


        for (int i = 0; i < array.length-1; i++) {
            for (int j = 0; j < array.length - 1; j++) {
                if (array[j] > array[j + 1]) {
                    int temp =array[j];
                    array[j] = array[j + 1];
                    array[j+1]=temp;
                }
            }
        }

            System.out.println(Arrays.toString(array));

   }

}
