
// Example 1:

// Input: pushed = [1,2,3,4,5], popped = [4,5,3,2,1]
// Output: true

// Explanation: We might do the following sequence:
// push(1), push(2), push(3), push(4),
// pop() -> 4,
// push(5),
// pop() -> 5, pop() -> 3, pop() -> 2, pop() -> 1

// Example 2:

// Input: pushed = [1,2,3,4,5], popped = [4,3,5,1,2]
// Output: false

// Explanation: 1 cannot be popped before 2.

import java.util.ArrayDeque;
import java.util.Deque;

public class Leetcode_946 {

    public static boolean validateStackSequences(int[] pushed, int[] popped) {

        Deque<Integer> stack = new ArrayDeque<>();

        int i = 0;
        int j = 0;

        while (j < popped.length) {

            if (!stack.isEmpty() && stack.peek() == popped[j]) {
                stack.pop();
                j++;
            } else if (i != pushed.length && pushed[i] != popped[j]) {
                stack.push(pushed[i]);
                i++;
            } else if(i != pushed.length && pushed[i] == popped[j]) {
                i++;
                j++;
            } else {
                return false;
            }
        }

        return stack.isEmpty();
    }

    public static void main(String[] args) {

        // int[] push = {1,2,3,4,5};
        // int[] pop = {4,5,3,2,1};
        
        int[] push = {2,1,0};
        int[] pop = {1,2,0};

        System.out.println("Is Valid? : " + validateStackSequences(push, pop));
    }
}
