class Solution {
        public int[] twoSum(int[] nums, int target) {
        Map<Integer, Integer> solution = new HashMap<>();

        int i = 0;
        for (var num : nums) {
            var expectedDifference = target - num;

            if (solution.get(expectedDifference) != null) {
                return new int[] {solution.get(expectedDifference), i};
            }

            solution.put(num, i);
            i++;
        }

        throw new RuntimeException("No solution");
    }
}
