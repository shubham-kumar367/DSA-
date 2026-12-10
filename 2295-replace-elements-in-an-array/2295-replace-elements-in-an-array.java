class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {

        HashMap<Integer, Integer> map = new HashMap<>();

        // Store each number and its index
        for (int i = 0; i < nums.length; i++) {
            map.put(nums[i], i);
        }

        // Perform replacement operations
        for (int[] op : operations) {

            int oldValue = op[0];
            int newValue = op[1];

            // Find the index of oldValue
            int index = map.get(oldValue);

            // Replace the element
            nums[index] = newValue;

            // Update the HashMap
            map.remove(oldValue);
            map.put(newValue, index);
        }

        return nums;
    }
}
