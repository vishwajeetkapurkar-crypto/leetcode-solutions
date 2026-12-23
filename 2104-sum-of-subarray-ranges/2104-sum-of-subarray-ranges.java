class Solution {
    public long subArrayRanges(int[] nums) {

        long result=0;
        
        for (int i=0 ; i<nums.length ; i++){

            int largest=nums[i];
            int smallest=nums[i];

            for(int j=i; j<nums.length ; j++){
                if(nums[j]>largest){
                    largest=nums[j];
                }

                else if(nums[j]<smallest){
                    smallest=nums[j];
                }

                result+= (long) (largest-smallest);
            }           
        }
        return result;
    }
}