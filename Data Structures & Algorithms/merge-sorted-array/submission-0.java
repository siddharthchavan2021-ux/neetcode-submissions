class Solution {
    public void merge(int[] nums1, int m, int[] nums2, int n) {
        int a=0;
        int b=0;
        int[] nums3 = new int[m + n];

        for(int i=0 ; i< m+n ; i++ )
        {
            if(a>=m)
            {
                nums3[i]=nums2[b];
                b++;
            }

            else if(b>=n)
            {
                nums3[i]=nums1[a];
                a++;
            }
            else if(nums1[a]<nums2[b])
            {
                nums3[i]=nums1[a];
                a++;
            }
            else
            {
                nums3[i]=nums2[b];
                b++;
            }
        }
        for(int i = 0; i < m+n; i++)
{
    nums1[i] = nums3[i];
}
    }
}