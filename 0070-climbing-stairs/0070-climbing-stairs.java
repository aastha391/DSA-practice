class Solution {
    public int climbStairs(int n) {
        // int[] dp=new int[n+1];
        // return solve(dp,n);
        int[] dp=new int[n+1];
        Arrays.fill(dp,-1);
        return solve(n,dp);
    }

    static int solve(int n,int[] dp){
        if(n<=1) return 1;

        if(dp[n]!=-1){
            return dp[n];
        }

        return dp[n]=solve(n-1,dp)+solve(n-2,dp);
    }

    // static int solve(int[] dp,int n){
    //     if(n==1) return 1;
    //     if(n==2) return 2;

    //     if(dp[n]!=0){
    //         return dp[n];
    //     }

    //     dp[n]=solve(dp,n-1)+solve(dp,n-2);
    //     return dp[n];
    // }
}

