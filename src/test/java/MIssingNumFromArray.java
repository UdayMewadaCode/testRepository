package test.java;

public class MIssingNumFromArray {
    public static void main(String[] args) {
        missingNum();
    }

    private static void missingNum() {
        int array[] = {1,2,3,5};

        int n = array.length + 1;
        int expactedSum = n * (n + 1) / 2;
        int actualsum = 0;

        int result=0;
        for (int num : array) {
            actualsum += num;
             result = expactedSum - actualsum;

        }
        System.out.println(result);
    }
    }
