class Solution {
    public int longestConsecutive(int[] nums) {
        int result = 0;
        Set<Integer> set = new HashSet<>();

        for (int num : nums) {
            set.add(num);
        }

        for (int num : set) {
            if (!set.contains(num - 1)) {
                int length = 0;
                while (set.contains(num)) {
                    num++;
                    length++;
                }
                result = Math.max(result, length);
            }
        }

        return result;
    }
}
