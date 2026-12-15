// Bucket Sort — O(n)
// Instead of sorting numbers by their frequencies, we can group numbers into buckets according to how often they appear.

//Create buckets where the index represents frequency.


// We start from the highest frequency bucket and move backward, collecting numbers until we have k elements.


class Solution {
    public int[] topKFrequent(int[] nums, int k) {

        Map<Integer, Integer> count = new HashMap<>();
        for(int n: nums){
            count.merge(n,1,Integer::sum);

        }

        List<Integer>[] buckets = new List[nums.length + 1];

        for(Map.Entry<Integer, Integer> e : count.entrySet()){
            int freq = e.getValue();
            if (buckets[freq] == null) {
                buckets[freq] = new ArrayList<>();
            }
            buckets[freq].add(e.getKey());
        }

        int idx = 0;
        int[] res = new int[k];
        

        for(int i = buckets.length - 1; i >= 0 && idx < k ; i-- ){
            if(buckets[i] == null) continue;
            for(int num : buckets[i]){
                res[idx++] = num;
                if(idx == k) break;
            }
        }
        
        return res;
    }
}