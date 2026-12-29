class Solution {
    public int minimumIndex(int[] capacity, int itemSize) {
        int minIndex = -1;
        int min = Integer.MAX_VALUE;
        for(int i = 0; i < capacity.length;i++){
            if(capacity[i] >= itemSize){
                if(capacity[i] == itemSize) return i;

                if(capacity[i] - itemSize < min){
                    minIndex = i;
                    min = capacity[i] - itemSize;
                }
            }
        }
        return minIndex;
    }
}