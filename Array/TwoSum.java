import java.util.Arrays;
class Solution {
    public int[] twoSum(int[] numbers, int target) {
        int start = 0;
        int end = numbers.length - 1;
        while(start<end)
        {
            int sum = numbers[start] + numbers[end];
            if(sum == target)
            {
                return new int[] {start + 1, end + 1};
            }else if(sum < target)
            {
                start++;
            }else
            {
                end--;
            }
        }
        return new int[] {};
    }
}

class TwoSum{
    public static void main(String[] args) {
        int nums[] = {1,2,3,4,8};
        Solution sol = new Solution();
        int result[] = sol.twoSum(nums,7);
        System.out.println(Arrays.toString(result));
    }
}