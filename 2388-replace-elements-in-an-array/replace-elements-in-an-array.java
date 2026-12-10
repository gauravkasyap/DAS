class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
         int n = operations.length;
        HashMap<Integer,Integer> contain = new HashMap<>();
        for (int i=0; i<nums.length;i++){
            contain.put(nums[i],i);
        }
        for (int i=0; i<n; i++) {
        int idx= contain.get(operations[i][0]);
         nums[idx] = operations[i][1];
         contain.remove(operations[i][0]);
         contain.put(nums[idx],idx);
        }

        return nums;
    }
}