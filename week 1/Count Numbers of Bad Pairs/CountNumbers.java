import java.util.*;

public class CountNumbers {
    public static void main(String[] args) {
        int[] nums = {4, 1, 3, 3};
        System.out.println(countBadPairs(nums));
    }

    static long countBadPairs(int[] nums) {
        HashMap<Integer, Integer> map = new HashMap<>();
        long good = 0, n = nums.length;

        for (int i = 0; i < n; i++) {
            int key = nums[i] - i;
            good += map.getOrDefault(key, 0);
            map.put(key, map.getOrDefault(key, 0) + 1);
        }

        return n * (n - 1) / 2 - good;
    }
}
