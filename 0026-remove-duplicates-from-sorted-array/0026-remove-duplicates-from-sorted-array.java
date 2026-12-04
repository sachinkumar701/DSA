class Solution {
    public int removeDuplicates(int[] nums) {

        //empty array
        if(nums.length == 0) {
            return 0;
        }

        //pointer for unique elemnts
        int i = 0;

        //traverse from second element

        for(int j = 1; j < nums.length; j++){
            //if current element is different from last unique element

            if(nums[j] != nums[i]) {
                i++;
                nums[i] = nums[j];
            }
        }
        
        //number of unique elemnts
        return i + 1;
    }
}