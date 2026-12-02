class Solution {
    public boolean checkString(String s) {
        //find the first b
        int firstB = s.indexOf('b');
        System.out.println(firstB);
        if(firstB < 0){
            return true;
        }

        //from here we loop to the end and if we see an a its false

        for(int i = firstB; i < s.length(); i++){
            if(s.charAt(i) == 'a'){
                return false;
            }
        }

        return true;
        
    }
}