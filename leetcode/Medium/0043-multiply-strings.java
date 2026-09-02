// 43. Multiply Strings
// https://leetcode.com/problems/multiply-strings/
// Difficulty: Medium

class Solution {
    public String multiply(String num1, String num2) {
        if (num1.equals("0") || num2.equals("0")) return "0";
        int[] ans = new int[num1.length() + num2.length() + 1];
        int maxi = 0;
        for(int i=num1.length()-1; i>=0; i--) {
            int dnum1 = num1.charAt(i) - '0';
            int carry = 0, ai=num1.length()-i-1;
            for(int j=num2.length()-1; j>=0; j--,ai++) {
                int dnum2 = num2.charAt(j) - '0';
                int dmul = dnum1 * dnum2 + carry + ans[ai];
                ans[ai] = dmul%10;
                carry = dmul/10;
                maxi = Math.max(ai, maxi);
            }
            if (carry > 0) {
                ans[ai] += carry;
                maxi = Math.max(ai, maxi);
            }
        }
        StringBuilder ansStr = new StringBuilder();
        for (int i = maxi; i >= 0; i--) {
            ansStr.append(ans[i]);
        }
        return ansStr.toString();
    }
}
