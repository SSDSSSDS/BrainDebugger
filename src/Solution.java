import java.util.ArrayList;

public class Solution {

    public int removeDuplicates(int[] nums) {
        int count = 0;
        ArrayList<Integer> numsShort = new ArrayList<>();

        for(int i = 0; i<nums.length -1; i++) {
            if(nums[i] != nums[i + 1]){
                count++;
                numsShort.add(nums[i]);
            }
        }
        if(!numsShort.contains(nums[nums.length - 1])){
            numsShort.add(nums[nums.length - 1]);
            count ++;
        }
        System.out.println(numsShort);
        return count;

    }
}
