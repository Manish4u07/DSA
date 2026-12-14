class Solution {
    public int subarraySum(int[] nums, int k) {
        HashMap<Integer, Integer> sumCountMap = new HashMap<>();
        sumCountMap.put(0, 1);
        int prefixSum = 0;
        int result = 0;
        for (int num : nums) {
            prefixSum += num;
            if (sumCountMap.containsKey(prefixSum - k)) {
                result += sumCountMap.get(prefixSum - k);
            }

            sumCountMap.put(prefixSum, sumCountMap.getOrDefault(prefixSum, 0) + 1);
        }
        return result;
    }
}