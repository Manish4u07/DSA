// import java.util.HashMap;

// class Solution {
//     public int[] twoSum(int[] nums, int target) {
//         HashMap<Integer, Integer> map = new HashMap<>();

//         for (int i = 0; i < nums.length; i++) {
//             int needed = target - nums[i];

//             if (map.containsKey(needed)) {
//                 return new int[] { map.get(needed), i };
//             }

//             map.put(nums[i], i);
//         }

//         return new int[] {};
//     }
// }
class Solution {
    public int[] twoSum(int[] nums, int target) {

        for(int i=1 ; i<nums.length ; i++)
        {
            for(int j=i ; j<nums.length; j++)
            {
                if(nums[j] + nums[j-i] == target)
                {
                    return new int[]{j-i,j};
                }
            }
        }
        return null;
    }
}