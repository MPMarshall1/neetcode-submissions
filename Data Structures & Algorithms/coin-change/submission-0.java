class Solution {
    public int coinChange(int[] coins, int amount) {
        int[] t = new int[amount+1];
        t[0] = 0;
        for (int i = 1; i <= amount; i++) {
            int min = 99999;
            for (int coin : coins) {
                if (i >= coin) {
                    if (t[i-coin] != -1) {
                        min = Math.min(min, 1+t[i-coin]);
                    }
                }
            }
            t[i] = (min==99999) ? -1 : min;
        }
        return t[amount];
    }
}
