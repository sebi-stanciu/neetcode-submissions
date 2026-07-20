class Solution {
    public boolean hasDuplicate(int[] nums) {
        Set<Integer> seen = new HashSet<>();
        
        for (var num : nums) {
            if (!seen.add(num)) {
                return Boolean.TRUE;
            }
        }
        
        return Boolean.FALSE;
    }
}