class Solution {
    public String thousandSeparator(int n) {
        if(n == 0) return "0";
        int k = 0;
        StringBuilder s = new StringBuilder();

        while(n > 0){
            k++;
            int lst = n % 10;
            n /= 10;
            s.append(lst);
            if(k == 3 && n != 0){
                s.append('.');
                k = 0;
            }
        }

        return s.reverse().toString();
    }
}