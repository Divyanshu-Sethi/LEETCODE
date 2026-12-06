class Solution {
    public int[] twoSum(int[] nums, int target) {
       HashMap<Integer, Integer> map = new HashMap<>();

       for(int i=0;i<nums.length;++i){
        int surplus = target - nums[i];

        if(map.containsKey(surplus)){
            return new int[] {map.get(surplus), i};
        }
        map.put(nums[i],i);
       }
       return new int[] {};
    }
}