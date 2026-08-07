package java8;

import org.w3c.dom.Node;

import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

public class ListOfLinkedList {
    public static void main(String[] args) {
        sortLinkedList();
        
        middleElementLinkedList();
    }

    private static void middleElementLinkedList() {


    }

    private static void sortLinkedList() {

        List<Integer> list = new LinkedList<>(Arrays.asList(2,7,4,10,3));
         int size=list.size();
        for (int i = 0; i <size-1 ; i++) {
            for (int j = 0; j <size-1 ; j++) {
                int currentVal=list.get(j);
                int nextValue=list.get(j+1);

                if(currentVal>nextValue){
                    list.set(j,nextValue);
                    list.set(j+1,currentVal);
                }
            }
        }
        System.out.println(list);

    }

}