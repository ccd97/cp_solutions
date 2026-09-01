// 1205. Defanging an IP Address
// https://leetcode.com/problems/defanging-an-ip-address/
// Difficulty: Easy

class Solution {
    public String defangIPaddr(String address) {
        return address.replace(".", "[.]");
    }
}
