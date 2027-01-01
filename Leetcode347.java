class pair{
    int first;
    int second;
    pair(int f,int s){
        first=f;
        second=s;
    }
}

class Solution {
    public int[] topKFrequent(int[] nums, int k){
PriorityQueue<pair> pq = new PriorityQueue<>(
    (b,a) -> a.second - b.second
);        
        Arrays.sort(nums);
        int freq=1;

        for(int i=0;i<nums.length-1;i++){
            if(nums[i]==nums[i+1]){
                freq++;
            }else{
                pair p=new pair(nums[i],freq);
                pq.add(p);
                freq=1;
                continue;
            }
        }
        pair p = new pair(nums[nums.length - 1], freq);
        pq.add(p);
        int[] arr=new int[k];
        for(int i=0;i<k;i++){
            pair pp=pq.poll();
            arr[i]=pp.first;
        }

        return arr;
    }
}
