class Solution {
    public String trafficSignalColor(int timer) {
        if (timer == 0) {
            return "Green";
        }

        if (timer == 30) {
            return "Orange";
        }

        if (timer > 30 && timer <= 90) {
            return "Red";
        }

        return "Invalid";
    }
}


public class exercise_3894 {
    public static void main(String[] args) {
        Solution solution = new Solution();
        System.out.println(solution.trafficSignalColor(60));
        System.out.println(solution.trafficSignalColor(5));
    }
}
