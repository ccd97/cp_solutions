// 68. Text Justification
// https://leetcode.com/problems/text-justification/
// Difficulty: Hard

class Solution {
    public List<String> fullJustify(String[] words, int maxWidth) {
        List<String> ans = new ArrayList<>();
        int pidx = 0, width = 0;
        for(int i=0; i<words.length+1; i++) {
            if(i != words.length && width + words[i].length() <= maxWidth) {
                width += words[i].length() + 1;
            }
            else {
                StringBuilder sb = new StringBuilder();
                if(i == words.length) {
                    for(int j=pidx; j<words.length; j++) {
                        sb.append(words[j]);
                        if(j < words.length-1) sb.append(" ");
                    }
                }
                else if(i - pidx == 1) {
                    sb.append(words[pidx]);
                }
                else {
                    width--;
                    for(int j=pidx; j<i-1; j++) {
                        int spaces = Math.ceilDiv(maxWidth-width, (i-j-1));
                        width += spaces;
                        sb.append(words[j]).append(" ".repeat(spaces+1));
                    }
                    sb.append(words[i-1]);
                }
                if(maxWidth-sb.length() >= 0)
                    sb.append(" ".repeat(maxWidth-sb.length()));
                ans.add(sb.toString());
                if(i == words.length)
                    break;
                pidx = i;
                width = words[i].length() + 1;
            }
        }
        return ans;
    }
}
