// 2556. Convert the Temperature
// https://leetcode.com/problems/convert-the-temperature/
// Difficulty: Easy

class Solution {
    public double[] convertTemperature(double celsius) {
        return new double[]{celsius+273.15, celsius*1.80+32.00};
    }
}
