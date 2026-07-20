class Solution {
    public boolean hasDuplicate(int[] nums) {
        Set<Integer> differentNums = new HashSet<>();
        
        for (int num:nums) {
            differentNums.add(num);
        }
        
        if (differentNums.size() != nums.length) 
            return Boolean.TRUE;
        return Boolean.FALSE;
    }
}