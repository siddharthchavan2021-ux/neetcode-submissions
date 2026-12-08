    class Solution {
        public int[] getConcatenation(int[] nums) {
            int size = nums.length;
            int[] fnums = new int[size*2];

            for(int i=0 ; i<size*2;i++)
            {
                if(i<size)
                {
                    fnums[i]=nums[i];
                }
                else
                {   
                    fnums[i]=nums[i-size];
                }
            }
            return fnums;
            
        }
    }