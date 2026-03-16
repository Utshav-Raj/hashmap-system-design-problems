package com.systemdesign.hashmap;

import java.util.*;

public class TransactionAnalyzer {

    public List<int[]> findTwoSum(int[] nums, int target) {

        Map<Integer, Integer> map = new HashMap<>();
        List<int[]> result = new ArrayList<>();

        for (int num : nums) {

            int complement = target - num;

            if (map.containsKey(complement)) {
                result.add(new int[]{num, complement});
            }

            map.put(num, 1);
        }

        return result;
    }
}