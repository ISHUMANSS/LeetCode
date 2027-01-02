class Solution {
    public int secondHighest(String s) {

        //get rid of all alpa characters
        String digits = s.replaceAll("[^0-9]", "");
        System.out.println(digits);

        //check there are still things in the string
        if(digits.length() == 0){
            return -1;
        }

        //now that we only have digits we are gonna sort to find the highest
        char[] chars = digits.toCharArray();
        Arrays.sort(chars);
        String sorted = new String(chars);
        System.out.println(sorted);

        int secondHighest = -1;

        //check not all the digits are the same
        //as if they are all the same then it can't have a second highest
        for(int i = sorted.length() - 1; i > 0; i --){
            if(sorted.charAt(i - 1) < sorted.charAt(i) ){
                secondHighest = sorted.charAt(i - 1) - '0'; //convert back to int
                System.out.println(secondHighest);
                break;

            }
        }


        


        return secondHighest;
        
    }
}