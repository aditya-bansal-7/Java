class Solution {
    public String arrangeWords(String text) {
        String[] arr = text.split(" ");

        

        for(int i = 0; i< arr.length;i++){

            int prev = i-1;

            String cur = arr[i];

            

            while(prev >= 0 && arr[prev].length() > cur.length()){
                arr[prev + 1] = arr[prev];
                prev--;
            }

            arr[prev + 1] = cur;

        }

        String ans = "";

        for(int i = 0; i < arr.length -1; i++){
            if(i == 0){
                ans += Character.toUpperCase(arr[i].charAt(i));
                ans += arr[i].substring(1);
                ans += " ";
            } else {
                ans += Character.toLowerCase(arr[i].charAt(0));
                ans += arr[i].substring(1);
                ans += " ";
            }
        }
        ans += Character.toLowerCase(arr[arr.length -1 ].charAt(0));
                ans += arr[arr.length -1].substring(1);
        
        return ans;
    }
}