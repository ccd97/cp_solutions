// 1183. Statistics from a Large Sample
// https://leetcode.com/problems/statistics-from-a-large-sample/
// Difficulty: Medium

class Solution {
    public double[] sampleStats(int[] count) {
        int mn = -1, mx = 0, mxcnt = 0, mode = 0, tcnt = 0;
        for(int i=0; i<256; i++) {
            if(count[i]==0) continue;
            tcnt += count[i];
            if(mn == -1 && count[i]!=0) mn = i;
            if(count[i]!=0) mx = i;
            if(count[i] > mxcnt) {
                mxcnt = count[i];
                mode = i;
            }
        }
        int ctn = 0;
        double mean = 0, median = -1;
        for(int i=0; i<256; i++) {
            if(count[i]==0) continue;
            ctn += count[i];
            mean += 1.0*count[i]*i/tcnt;
            if(median == -1) {
                if(tcnt%2==1 && (tcnt+1)/2 <= ctn) median = i;
                if(tcnt%2==0 && tcnt/2+1 <= ctn) median = i;
                if(tcnt%2==0 && tcnt/2 == ctn) {
                    median = i;
                    do{
                        i++;
                    }while(count[i]==0);
                    median = (median + i)/2.0;
                    i--;
                }
            }
        }
        return new double[]{mn, mx, mean, median, mode};
    }
}
