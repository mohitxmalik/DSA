class Solution {
    public int minElement(int[] nums) {
        int smallest=nums[0];
        for(int i=0;i<nums.length;i++){
            
            int pickedNumber=nums[i];
            int sum=0;
            while (pickedNumber>0){
                sum+=pickedNumber%10; // Gets last digit
                pickedNumber=pickedNumber/10; // Deletes last number
            }
            nums[i]=sum;
            if(nums[i]<smallest){
                smallest=nums[i];
            }


        }
        return smallest;
    }
}