
import java.util.*;

class Solution {

    public int minimumPairRemoval(int[] nums) {

        ArrayList<Integer> list = new ArrayList<>();

        for (int num : nums) {
            list.add(num);
        }

        int operations = 0;

        while (true) {

            // Check whether array is non-decreasing
            boolean sorted = true;

            for (int i = 0; i < list.size() - 1; i++) {

                if (list.get(i) > list.get(i + 1)) {
                    sorted = false;
                    break;
                }
            }

            if (sorted) {
                break;
            }

            // Find adjacent pair with minimum sum
            int minSum = Integer.MAX_VALUE;
            int index = 0;

            for (int i = 0; i < list.size() - 1; i++) {

                int sum = list.get(i) + list.get(i + 1);

                if (sum < minSum) {
                    minSum = sum;
                    index = i;
                }
            }

            // Replace pair with their sum
            list.set(index, minSum);
            list.remove(index + 1);

            operations++;
        }

        return operations;
    }
}
