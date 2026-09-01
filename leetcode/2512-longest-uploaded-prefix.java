// 2512. Longest Uploaded Prefix
// https://leetcode.com/problems/longest-uploaded-prefix/
// Difficulty: Medium

class LUPrefix {

    BitSet bits;
    int curr = 0;

    public LUPrefix(int n) {
        this.bits = new BitSet(n+1);
    }

    public void upload(int video) {
        bits.set(video);
        while(bits.get(curr+1)) curr++;
    }

    public int longest() {
        return curr;
    }
}

/**
 * Your LUPrefix object will be instantiated and called as such:
 * LUPrefix obj = new LUPrefix(n);
 * obj.upload(video);
 * int param_2 = obj.longest();
 */
