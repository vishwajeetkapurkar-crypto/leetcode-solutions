class Solution {
    public long subArrayRanges(int[] nums) {

        long result=0;
        
        for (int i=0 ; i<nums.length ; i++){

            long largest=nums[i];
            long smallest=nums[i];

            for(int j=i; j<nums.length ; j++){
                if(nums[j]>largest){
                    largest=nums[j];
                }

                else if(nums[j]<smallest){
                    smallest=nums[j];
                }

                result+= (largest-smallest);
            }           
        }
        return result;
    }
}