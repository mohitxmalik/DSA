1class Solution {
2    public int minElement(int[] nums) {
3        int smallest=nums[0];
4        for(int i=0;i<nums.length;i++){
5            
6            int pickedNumber=nums[i];
7            int sum=0;
8            while (pickedNumber>0){
9                sum+=pickedNumber%10; // Gets last digit
10                pickedNumber=pickedNumber/10; // Deletes last number
11            }
12            nums[i]=sum;
13            if(nums[i]<smallest){
14                smallest=nums[i];
15            }
16
17
18        }
19        return smallest;
20    }
21}