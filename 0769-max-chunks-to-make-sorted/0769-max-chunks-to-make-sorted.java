class Solution {
    public int maxChunksToSorted(int[] nums) {
        int max = 0;
        int count=0;
        for(int i=0;i< nums.length;i++){
            max=Math.max(max,nums[i]);
            if(max==i){
                count++;
            }
        }
        return count;
    }
}