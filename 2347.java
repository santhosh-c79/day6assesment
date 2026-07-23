class Solution {
    public String bestHand(int[] ranks, char[] suits) {
        boolean flush = true;
        for (int i = 1; i < suits.length; i++) {
            if (suits[i] != suits[0]) {
                flush = false;
                break;
            }
        }
        if (flush) {
            return "Flush";
        }
        int[] count = new int[14]; 
        int maxFreq = 0;
        for (int rank : ranks) {
            count[rank]++;
            maxFreq = Math.max(maxFreq, count[rank]);
        }
        if (maxFreq >= 3) {
            return "Three of a Kind";
        }
        if (maxFreq == 2) {
            return "Pair";
        }
        return "High Card";
    }
}