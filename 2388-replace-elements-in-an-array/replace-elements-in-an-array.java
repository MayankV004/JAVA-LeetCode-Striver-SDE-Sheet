class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        Map<Integer , Integer> map = new HashMap<>();

        for(int i = 0 ; i < nums.length ; i++){
            map.put(nums[i] , i);
        }

        for(int []ops : operations){
            int idx = map.get(ops[0]);
            nums[idx] = ops[1];
            map.remove(ops[0]);
            map.put(ops[1] , idx);
        }

        return nums;
    }
}