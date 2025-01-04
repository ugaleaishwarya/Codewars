class GrassHopper{

public static int findAverage (int[] nums)
{
int sum=0;
for(int i=0;i<nums.length;i++)
    { 
        sum=sum+nums[i];
    }
   return sum/nums.length;
}
  
}

