class Solution {
    public int longestConsecutive(int[] nums) {
        HashSet<Integer> set = new HashSet<>();
        int result = 0;

        for (int num : nums) {
            set.add(num);
        }

        for (int num : set) {
            if (!set.contains(num - 1)) {
                int curr = 0;
                while (set.contains(num)) {
                    num++;
                    curr++;
                }
                result = Math.max(result, curr);
            }
        }

        return result;
    }
}
