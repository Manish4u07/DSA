// class Solution {
//     public static int maxSubArray(int[] nums) {
//         int cs=nums[0];
//         int ms=nums[0];
//          for(int i=1;i<nums.length;i++){
//             if(cs+nums[i]>nums[i]){
//                 cs= cs+nums[i];
//             }else{
//                 cs=nums[i];
//             }
//             if(ms<cs){
//                 ms=cs;
//             }
//          }
//          return ms;
//     }
// }
class Solution {
    public int maxSubArray(int[] nums) {
        int sum=0;
        int max=Integer.MIN_VALUE;

        for(int i=0;i<nums.length;i++){
            sum+=nums[i];
            max = Math.max(max,sum);
            sum = sum<0?0:sum;
        }
        return max;
        
    }
}