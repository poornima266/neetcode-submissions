class Solution {
    public boolean hasDuplicate(int[] nums) {
        Set<Integer> hashSet = new HashSet<>(); // hash set only stores key values 
    // iterate through the hashset and check if that value is already in it
    // if in it already, its a duplicate
        for (int i=0; i< nums.length; i++) { 
            if (hashSet.contains(nums[i]))
                return true;
            else 
                hashSet.add(nums[i]);
        }
        return false;
    }
    

}