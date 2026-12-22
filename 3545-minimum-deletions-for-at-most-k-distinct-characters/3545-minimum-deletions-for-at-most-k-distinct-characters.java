class Solution {
    public int minDeletion(String s, int k) {
        Map<Character, Integer> mpp = new HashMap<>();

        for(char c: s.toCharArray()) {
            mpp.put(c, mpp.getOrDefault(c, 0) + 1);
        }
        
        PriorityQueue<Integer> pq = new PriorityQueue<>();
        
        for(int val: mpp.values()) {
            pq.offer(val);
        }

        int ans = 0;

        while(pq.size() > k) {
            ans += pq.poll();
        }
        return ans;
    }
}