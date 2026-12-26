class Solution {
    public int minimumRefill(int[] p, int ca, int cb) {
        int refil = 0;

        int left = 0;
        int right = p.length-1;

        int lc = ca;
        int rc = cb;

        while(left < right){
            if(p[left] > lc){
                refil++;
                lc = ca - p[left];
            }else{
                lc -= p[left];
            }

            if(p[right] > rc){
                refil++;
                rc = cb - p[right];
            }else{
                rc -= p[right];
            }
            left++;
            right--;
        }

        if(left == right){
            int max = Math.max(lc,rc);
            if(p[left] > max) refil++;
        }
        return refil;
    }
}