class Solution {
    public String generateTheString(int n) {
        String ans = "";
        boolean needToAdd = false;
        if(n % 2 == 0){
            //add all of the 
            for(int i = 0; i < n - 1; i ++){
                ans = ans + "a";
            }
            needToAdd =  true;


        }
        else{
            //is odd
            //so we can just fill up the whole thing
            for(int i = 0; i < n; i ++){
                ans = ans + "a";
            }

        }

        if(needToAdd){
            ans = ans + "b";
        }

        return ans;

        
    }
}