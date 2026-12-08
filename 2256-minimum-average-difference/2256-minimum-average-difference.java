
class Solution {
    public int minimumAverageDifference(int[] nums) {

        int n = nums.length;

        long[] prefix = new long[n];

        prefix[0] = nums[0];

        // Calculate prefix sum
        for(int i = 1; i < n; i++) {
            prefix[i] = prefix[i-1] + nums[i];
        }

        long minDiff = Long.MAX_VALUE;
        int answer = 0;

        long totalSum = prefix[n-1];

        for(int i = 0; i < n; i++) {

            long leftSum = prefix[i];

            long rightSum = totalSum - leftSum;

            long leftAvg = leftSum / (i + 1);

            long rightAvg = 0;

            if(i != n - 1) {
                rightAvg = rightSum / (n - i - 1);
            }

            long diff = Math.abs(leftAvg - rightAvg);

            if(diff < minDiff) {
                minDiff = diff;
                answer = i;
            }
        }

        return answer;
    }
}
