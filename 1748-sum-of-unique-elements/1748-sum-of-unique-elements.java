class Solution {
    public int sumOfUnique(int[] nums) {
        int hash[] = new int[256];
        int sum = 0;
        for(int i = 0 ; i < nums.length; i++) {
            if(hash[nums[i]] == 0)
            {
                sum += nums[i];
            } else if(hash[nums[i]] == 1) {
                sum -= nums[i];
            }
            hash[nums[i]]++;
        }
        return sum;
        
    }
}