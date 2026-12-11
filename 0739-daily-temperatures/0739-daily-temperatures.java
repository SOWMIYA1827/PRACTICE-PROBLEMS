import java.util.*;

class Solution {
    public int[] dailyTemperatures(int[] temperatures) {

        int n = temperatures.length;
        int[] arr = new int[n];

        Stack<Integer> store = new Stack<>();

        for(int i = 0; i < n; i++) {

            while(!store.isEmpty() &&
                  temperatures[i] > temperatures[store.peek()]) {

                int prev = store.pop();

                arr[prev] = i - prev;
            }

            store.push(i);
        }

        return arr;
    }
}