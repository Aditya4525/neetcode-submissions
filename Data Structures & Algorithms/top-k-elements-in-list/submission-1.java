class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        Map<Integer,Integer> freq= new HashMap<>();
        for(int num: nums){
            freq.put(num,freq.getOrDefault(num,0)+1);
        }

        PriorityQueue<int[]> que= new PriorityQueue<>((a,b)->a[0]-b[0]);
        for(Map.Entry<Integer,Integer> entry:freq.entrySet()){
            que.offer(new int[]{entry.getValue(), entry.getKey()});
            if(que.size()>k){
                que.poll();
            }
        }

        int[] result= new int[k];
        for(int i=0;i<k;i++){
            result[i]=que.poll()[1];
        }
        return result;
        
    }
}
