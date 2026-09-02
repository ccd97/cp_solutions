// 1023. Time Based Key-Value Store
// https://leetcode.com/problems/time-based-key-value-store/
// Difficulty: Medium

class TimeMap {

    HashMap<String, List<Pair<Integer, String>>> mp;

    public TimeMap() {
        mp = new HashMap<>();
    }

    public void set(String key, String value, int timestamp) {
        Pair<Integer, String> pr = new Pair(timestamp, value);
        if(mp.containsKey(key)) {
            mp.get(key).add(pr);
        }
        else {
            List<Pair<Integer, String>> ll = new ArrayList<>();
            ll.add(pr);
            mp.put(key, ll);
        }
    }

    public String get(String key, int timestamp) {
        String ans = "";
        if(mp.containsKey(key)) {
            var l = mp.get(key);
            int mid, lo = 0, hi = l.size()-1;
            while(lo <= hi) {
                mid = (hi + lo) / 2;
                var ts = l.get(mid).getKey();
                if(ts == timestamp) return l.get(mid).getValue();
                else if(ts < timestamp) {
                    ans = l.get(lo).getValue();
                    lo = mid + 1;
                }
                else {
                    hi = mid - 1;
                }
            }
        }
        return ans;
    }
}

/**
 * Your TimeMap object will be instantiated and called as such:
 * TimeMap obj = new TimeMap();
 * obj.set(key,value,timestamp);
 * String param_2 = obj.get(key,timestamp);
 */
