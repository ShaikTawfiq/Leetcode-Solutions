import java.util.ArrayList;
import java.util.List;

class Solution {
    public int minimumPairRemoval(int[] nums) {
        List<Integer> arr = new ArrayList<>(nums.length);
        for (int num : nums) {
            arr.add(num);
        }
        int operations = 0;
        while (!isNonDecreasing(arr)) {
            int minSum = Integer.MAX_VALUE;
            int minIdx = 0;
            for (int i = 0; i < arr.size() - 1; i++) {
                int pairSum = arr.get(i) + arr.get(i + 1);
                if (pairSum < minSum) {
                    minSum = pairSum;
                    minIdx = i;
                }
            }
            arr.set(minIdx, minSum);
            arr.remove(minIdx + 1);
            operations++;
        }

        return operations;
    }

    private boolean isNonDecreasing(List<Integer> arr) {
        for (int i = 1; i < arr.size(); i++) {
            if (arr.get(i) < arr.get(i - 1)) {
                return false;
            }
        }
        return true;
    }
}