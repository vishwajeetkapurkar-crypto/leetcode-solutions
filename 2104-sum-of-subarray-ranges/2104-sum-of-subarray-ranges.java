class Solution {
    public long subArrayRanges(int[] nums) {

        long result=0;
        
        for (int i=0 ; i<nums.length ; i++){

            int largest=Integer.MIN_VALUE;
            int smallest=Integer.MAX_VALUE;

            for(int j=i; j<nums.length ; j++){
                if(nums[j]>largest){
                    largest=nums[j];
                }

                if(nums[j]<smallest){
                    smallest=nums[j];
                }

                result+= (long) (largest-smallest);
            }           
        }
        return result;
    }
}