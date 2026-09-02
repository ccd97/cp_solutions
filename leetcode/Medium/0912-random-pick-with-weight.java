// 912. Random Pick with Weight
// https://leetcode.com/problems/random-pick-with-weight/
// Difficulty: Medium

class Solution {

    Random random;
    int[] weight;
    int[] cweight;
    int total;

    public Solution(int[] w) {
        weight = w;
        random = new Random();
        total = 0;
        cweight = new int[w.length];
        for(int i=0; i<w.length; i++) {
            total += w[i];
            cweight[i] = total;
        }
    }

    public int pickIndex() {
        int rint = 1 + random.nextInt(total);
        int bsidx = Arrays.binarySearch(cweight, rint);
        if(bsidx < 0) bsidx = -1*(bsidx+1);
        return bsidx;
    }
}

/**
 * Your Solution object will be instantiated and called as such:
 * Solution obj = new Solution(w);
 * int param_1 = obj.pickIndex();
 */
