class Solution {
    public int minDeletion(String s, int k) {
        Map<Character , Integer> map = new HashMap<>();

        for(char ch : s.toCharArray()){
            map.put(ch , map.getOrDefault(ch , 0)+1);
        }

        if(map.size() <= k){
            return 0;
        }
        
        PriorityQueue<Integer> pq = new PriorityQueue<>();

        for(int value : map.values()){
            pq.offer(value);
        }

        int deletions = 0 ;
        while(pq.size() > k){
            deletions += pq.poll();
        }

        return deletions;
    }
}