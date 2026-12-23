import java.util.HashSet;

class Solution {
    public boolean containsDuplicate(int[] nums) {

        HashSet<Integer> numbers = new HashSet<>();

        for (int i = 0; i < nums.length; i++){

            boolean added = numbers.add(nums[i]);

            if (added == false){
                return true;
            }

        }

        return false;

    }
}