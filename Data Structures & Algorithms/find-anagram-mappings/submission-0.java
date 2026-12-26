class Solution {
    public int[] anagramMappings(int[] nums1, int[] nums2) {
        Map<Integer, Integer> indexOf = new HashMap<>();
        for (int i = 0; i < nums2.length; i++) {
            indexOf.put(nums2[i], i);
        }

        int[] mapping = new int[nums1.length];
        for (int i = 0; i < nums1.length; i++) {
            mapping[i] = indexOf.get(nums1[i]);
        }
        return mapping;
    }
}
