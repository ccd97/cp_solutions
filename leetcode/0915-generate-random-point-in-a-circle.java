// 915. Generate Random Point in a Circle
// https://leetcode.com/problems/generate-random-point-in-a-circle/
// Difficulty: Medium

class Solution {

    Random random;
    double radius;
    double x_center;
    double y_center;

    public Solution(double _radius, double _x_center, double _y_center) {
        random = new Random();
        radius = _radius;
        x_center = _x_center;
        y_center = _y_center;
    }

    public double[] randPoint() {
        double angle = random.nextDouble()*2*Math.PI;
        double r = radius*Math.sqrt(random.nextDouble()); // area = pi*r^2 -> so we sqrt
        double x = r*Math.cos(angle) + x_center;
        double y = r*Math.sin(angle) + y_center;
        return new double[]{x,y};
    }
}


/**
 * Your Solution object will be instantiated and called as such:
 * Solution obj = new Solution(radius, x_center, y_center);
 * double[] param_1 = obj.randPoint();
 */
