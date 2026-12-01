class Solution {
    public int nthUglyNumber(int n) {
      int[] dp = new int[n];

      dp[0] = 1 ;
      int p1=0 , p2 = 0 , p3 = 0 ;

      for(int i=1 ; i<n ; i++){

      int twomul = dp[p1] * 2 ;
      int thrmul = dp[p2] * 3 ;
      int fivmul = dp[p3] * 5 ;

      dp[i] = Math.min(twomul , Math.min(thrmul , fivmul));

      if( dp[i] == twomul ) p1++ ;
      if( dp[i] == thrmul ) p2++ ;
      if( dp[i] == fivmul ) p3++ ;
      }
    return dp[n-1];

    }
}