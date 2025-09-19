package com.test.zemoso;

import java.util.*;

import java.util.*;
import java.util.*;

public class RearrangeSubtractionBFS {

    private static final int START = 8015;
    private static final int SUBTRACT = 2165;
    private static final int TARGET = 2012;

    public static void main(String[] args) {
        bfsFindTarget(START, SUBTRACT, TARGET);
    }

    private static void bfsFindTarget(int start, int subNumber, int target) {
        Queue<State> queue = new LinkedList<>();
        Set<Integer> visited = new HashSet<>();

        queue.add(new State(start, new ArrayList<>(List.of(start))));
        visited.add(start);

        while (!queue.isEmpty()) {
            State current = queue.poll();
            int currentNumber = current.number;

            // Check if we've reached the target
            if (currentNumber == target) {
                System.out.println(" Reached target " + target + " in " + (current.path.size() - 1) + " steps.");
                System.out.println("  Path: " + current.path);
                return;
            }

            int result = currentNumber - subNumber;
            if (result < 1000) continue; // Skip invalid results

            // Generate all unique permutations of the result
            Set<String> permutations = generatePermutations(String.format("%04d", result));
            for (String permStr : permutations) {
                int perm = Integer.parseInt(permStr);
                if (perm < subNumber || visited.contains(perm)) continue;

                visited.add(perm);
                List<Integer> newPath = new ArrayList<>(current.path);
                newPath.add(perm);
                queue.add(new State(perm, newPath));
            }
        }

        System.out.println("❌ Could not reach target " + target + " from " + start);
    }

    private static Set<String> generatePermutations(String numStr) {
        Set<String> result = new HashSet<>();
        permute(numStr.toCharArray(), 0, result);
        return result;
    }

    private static void permute(char[] arr, int index, Set<String> result) {
        if (index == arr.length) {
            result.add(new String(arr));
            return;
        }
        for (int i = index; i < arr.length; i++) {
            swap(arr, i, index);
            permute(arr, index + 1, result);
            swap(arr, i, index);
        }
    }

    private static void swap(char[] arr, int i, int j) {
        char temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }

    // State class to track the current number and the path taken to reach it
    static class State {
        int number;
        List<Integer> path;

        public State(int number, List<Integer> path) {
            this.number = number;
            this.path = path;
        }
    }
}

