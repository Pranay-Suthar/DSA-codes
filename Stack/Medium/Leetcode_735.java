

// Example 1:

//     Input: asteroids = [5,10,-5]
//     Output: [5,10]
//     Explanation: The 10 and -5 collide resulting in 10. The 5 and 10 never collide.

// Example 2:

//     Input: asteroids = [8,-8]
//     Output: []
//     Explanation: The 8 and -8 collide exploding each other.

// Example 3:

//     Input: asteroids = [10,2,-5]
//     Output: [10]
//     Explanation: The 2 and -5 collide resulting in -5. The 10 and -5 collide resulting in 10.

// Example 4:

//     Input: asteroids = [3,5,-6,2,-1,4]​​​​​​​
//     Output: [-6,2,4]
//     Explanation: The asteroid -6 makes the asteroid 3 and 5 explode, 
//                 and then continues going left. On the other side, the asteroid 2 destroys -1. 
//                 Since 2 and 4 are both moving right, they never collide.

import java.util.ArrayDeque;
import java.util.Deque;

public class Leetcode_735 {
    
    public static int[] asteroidCollision(int[] asteroids) {
        Deque<Integer> stack= new ArrayDeque<>();

        for (int i = 0; i < asteroids.length; i++) {
            if (!stack.isEmpty()) {
                if (stack.peek() > 0 && asteroids[i] > 0) {
                    stack.push(asteroids[i]);
                } else if (stack.peek() < 0 && asteroids[i] < 0) {
                    stack.push(asteroids[i]);
                } else if (stack.peek() < 0 && asteroids[i] > 0) {
                    stack.push(asteroids[i]);
                } else {
                    while (!stack.isEmpty() && stack.peek() > 0 && stack.peek() < Math.abs(asteroids[i])) {
                            stack.pop();
                    }
                    if (stack.isEmpty()) {
                        stack.push(asteroids[i]);
                        continue;
                    }
                    if (stack.peek() > Math.abs(asteroids[i])) {
                        continue;
                    } else if (stack.peek() == Math.abs(asteroids[i])) {
                        stack.pop();
                        continue;
                    } else {
                        stack.push(asteroids[i]);
                    }
                }
                
            } else {
                stack.push(asteroids[i]);
            }
        }

        int idx = stack.size() - 1;
        int[] res = new int[stack.size()];

        while (!stack.isEmpty()) {
            res[idx--] = stack.pop();
        }
        return res;
    }

    public static void main(String[] args) {
        int[] asteroids = {3,5,-6,2,-1,4};

        int[] res = asteroidCollision(asteroids);

        for (int i : res) {
            System.out.print(i + " ");
        }
    }
}
