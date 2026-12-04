public class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        Map<Integer, Integer> count = new HashMap<>();
        List<Integer>[] freqs = new List[nums.length + 1];

        for (int i = 0; i < freqs.length; i++) {
            freqs[i] = new ArrayList<>();
        }

        for (int num : nums) {
            count.put(num, count.getOrDefault(num, 0) + 1);
        }

        for (Map.Entry<Integer, Integer> c : count.entrySet()) {
            freqs[c.getValue()].add(c.getKey());
        }

        int[] res = new int[k];
        int idx = 0;
        for (int i = freqs.length - 1; i > 0; i--) {
            for (int freq : freqs[i]) {
                res[idx++] = freq;
                if (idx == k) return res;
            }
        }
        return res;
    }
}