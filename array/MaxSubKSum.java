public class MaxSubKSum {
    public static void main(String[] args) {
        int[] nums = {1, 2, 1, 3, 1, 1, 1, 2, 1, 1, 2, 1, 3};
        int K = 5;
        int n = nums.length;
        int maxLength = 0;

        for (int i = 0; i < n; i++) {
            int sum = 0;

            for (int j = i; j < n; j++) {
                sum += nums[j];

                if (sum == K) {
                    int length = j - i + 1;
                    maxLength = Math.max(maxLength, length);
                }

                
                if (sum > K) {
                    break; 
                }
            }
        }

        System.out.println("Longest subarray length with sum " + K + ": " + maxLength);
    }
}
