class Solution {

    private void func(int index, int target, int[] nums, List<Integer> currList, List<List<Integer>> result) {
        if (target == 0) {
            result.add(new ArrayList<>(currList));
            return;
        }

        if (target < 0 || index < 0) {
            return;
        }

        currList.add(nums[index]);
        func(index, target - nums[index], nums, currList, result);

        currList.remove(currList.size() - 1);
        func(index - 1, target, nums, currList, result);
    }

    public List<List<Integer>> combinationSum(int[] nums, int target) {
        List<List<Integer>> result = new ArrayList<>();

        func(nums.length - 1, target, nums, new ArrayList<>(), result);

        return result;
    }
}
