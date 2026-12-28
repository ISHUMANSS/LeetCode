class Solution {
    public String generateTheString(int n) {
        //if we create a character array and just fill it it will also work
        char[] ans = new char[n];
        Arrays.fill(ans, 'a');

        //check if its even
        //if its even we need to change the first character
        if(n % 2 == 0){
            ans[0] = 'b';
        }
        String beepboop = new String(ans);

        return beepboop;

        //orginal answer but is slow

        // String ans = "";
        // boolean needToAdd = false;
        // if(n % 2 == 0){
        //     //add all of the 
        //     for(int i = 0; i < n - 1; i ++){
        //         ans = ans + "a";
        //     }
        //     needToAdd =  true;


        // }
        // else{
        //     //is odd
        //     //so we can just fill up the whole thing
        //     for(int i = 0; i < n; i ++){
        //         ans = ans + "a";
        //     }

        // }

        // if(needToAdd){
        //     ans = ans + "b";
        // }

        // return ans;

        
    }
}