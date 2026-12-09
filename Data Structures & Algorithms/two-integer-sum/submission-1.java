class Solution {
    public int[] twoSum(int[] nums, int target) {
        int[] nums1 = nums.clone();
        Arrays.sort(nums1);
        int i =0;
        int j = nums.length-1;
        int a=-1;
        int b=-1;
        while(i<j)
        {
            if(nums1[i]+nums1[j] == target)
            {
                for(int k = 0; k < nums.length; k++) 
                {
                    if(nums[k] == nums1[i] && a == -1) {
                        a = k;
                    } else if(nums[k] == nums1[j] && b == -1) {
                        b = k;
                    }
                }
                return new int[]{Math.min(a, b), Math.max(a, b)};
            }
            else if(nums1[i]+nums1[j] < target)
            {
                i++;
            }
            else if(nums1[i]+nums1[j] > target)
            {
                j--;
            }
            
        }
        return new int[]{a, b};
    }
}
