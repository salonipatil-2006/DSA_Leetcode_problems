class Solution {
    public int findGCD(int[] nums) {

        int largest = nums[0];
        int smallest = nums[0];

        for(int i=0;i<nums.length;i++)
        {
           if(nums[i]<smallest)
           {
             smallest = nums[i];
             }
            else
            {
              if(nums[i]>largest)
              {
                largest = nums[i];
                }
            }


        }

        while(smallest>0 && largest>0)
        {
            if(smallest>largest)
            {
                smallest = smallest%largest;
            }
            else
            {
                largest = largest%smallest;
             }
        }

        if(smallest==0)
        {
            return largest;
        }

        return smallest;



        
    }
}