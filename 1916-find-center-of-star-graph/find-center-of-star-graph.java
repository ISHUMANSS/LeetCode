class Solution {
    public int findCenter(int[][] edges) {
        //use a map to get the place and get the frequency to find how many connections each node has
        //the node which has more then one is the center

        Map<Integer, Integer> freqMap = new HashMap<>();
        for(int[] pair: edges){
            int left  = pair[0];
            int right = pair[1];
            int lFreq = freqMap.getOrDefault(left,0);
            int rFreq = freqMap.getOrDefault(right,0);
            lFreq++;
            rFreq++;
            if(lFreq > 1){
                return left;
            }
            if(rFreq > 1){
                return right;
            }
            freqMap.put(left, lFreq);
            freqMap.put(right, rFreq);
        }   
        return -1;
    }
}