class Solution {

    class Creator {
        String name;
        long tv = 0;
        String mp = "";
        int mpv = 0;

        public Creator(String name) {
            this.name = name;
        }

        public void addVideo(String video, int views) {
            tv += views;

            if (mp.isEmpty() || mpv < views) {
                mpv = views;
                mp = video;
            } else if (mpv == views && mp.compareTo(video) > 0) {
                mp = video;
            }
        }

    }

    public List<List<String>> mostPopularCreator(String[] creators, String[] ids, int[] views) {

        PriorityQueue<Creator> pq = new PriorityQueue<>((a, b) -> Long.compare(b.tv, a.tv));

        HashMap<String, Creator> map = new HashMap<>();

        for (int i = 0; i < ids.length; i++) {
            String c = creators[i];
            String v = ids[i];
            int view = views[i];

            if (map.containsKey(c)) {
                map.get(c).addVideo(v, view);
            } else {
                Creator cc = new Creator(c);
                map.put(c, cc);
                cc.addVideo(v, view);
                
            }
        }
        pq.addAll(map.values());

        List<List<String>> res = new ArrayList<>();

        long max = 0;

        while (!pq.isEmpty()) {
            Creator c = pq.poll();
            ArrayList<String> a = new ArrayList<>();
            a.add(c.name);
            a.add(c.mp);
            if (res.isEmpty()) {
                max = c.tv;
            }

            if (c.tv == max) {
                res.add(a);
            } else {
                break;
            }
        }

        return res;
    }
}