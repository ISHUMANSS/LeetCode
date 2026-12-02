class Solution {
    public boolean canAliceWin(int n) {

        boolean isAliceTurn = true;

        int stones = 10;

        while(n >= stones){
            isAliceTurn = !isAliceTurn;
            
            n = n - stones;
            stones --;
        }

        return !isAliceTurn;
        
    }
}