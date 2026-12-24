class Solution {
    public int similarPairs(String[] words) {
        ArrayList<HashSet<Character>> list = new ArrayList<>();

        for (int i = 0; i < words.length; i++) {
            list.add(new HashSet<>());

            for (int j = 0; j < words[i].length(); j++) {
                list.get(i).add(words[i].charAt(j));
            }
        }

        int count = 0;

        for (int i = 0; i < words.length; i++) {
            for (int j = i + 1; j < words.length; j++) {
                if (list.get(i).equals(list.get(j))) {
                    count++;
                }
            }
        }

        return count;
    }
}