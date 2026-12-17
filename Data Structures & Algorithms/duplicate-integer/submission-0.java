class Solution {
    public boolean hasDuplicate(int[] nums) {
        HashSet<Integer> numbers = new HashSet<>();
        for(int i = 0; i < nums.length; i++)
        {
            int j = nums[i];
            if(numbers.contains(j))
            {
                return true;
            }
            numbers.add(j);
        }
        return false;

    }
}