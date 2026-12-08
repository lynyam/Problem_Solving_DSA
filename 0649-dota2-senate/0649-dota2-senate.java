class Solution {
    public String predictPartyVictory(String senate) {
        int rCount, dCount, rBanRight, dBanRight;
        rCount = dCount = rBanRight = dBanRight = 0;

        int n = senate.length();
        int i = 0;
        boolean[] rights = new boolean[n];
        for (char c : senate.toCharArray()) {
            if (c == 'R') rCount++;
            else dCount++;
            rights[i] = true;
            i++;
        }


        while (true) {
            i = 0;
            while (i < n) {
                if (rights[i] == false){
                    i++;
                    continue;
                }
                char c = senate.charAt(i);
                if (c == 'R' && dBanRight > 0) {
                    dBanRight--;
                    rCount--;
                    rights[i] = false;
                    i++;
                    continue;
                }
                if (c == 'D' && rBanRight > 0) {
                    rBanRight--;
                    dCount--;
                    rights[i] = false;
                    i++;
                    continue;
                }
                if (c == 'R') rBanRight++;
                else dBanRight++;
                i++;
            }
            if (rCount == 0 || dCount == 0)
                break ;
        }
        return dCount == 0 ? "Radiant" : "Dire";

    }
}