class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        Set<List<Integer>> result = new HashSet<>();

        Arrays.sort(nums);
        for(int i =0; i<nums.length; i++){
            Set<Integer> seen = new HashSet<>();
            for(int j=i+1; j<nums.length; j++){
                int required = -nums[i]-nums[j];
                if(seen.contains(required)){
                    //found triplet
                    List<Integer> triplet = Arrays.asList(nums[i], required, nums[j]);
                    result.add(triplet);
                }
                seen.add(nums[j]);
            }
        }
        return new ArrayList<>(result);
    }
}