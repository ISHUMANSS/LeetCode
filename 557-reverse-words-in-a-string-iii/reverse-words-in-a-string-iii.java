public class Solution {
    public String reverseWords(String s) {
        //split it at white space
        String[] words = s.split("\\s+"); 

        StringBuilder reversed = new StringBuilder();

        //reverse each of the words and add them to the builder
        for (String word : words) {
            StringBuilder reversedWord = new StringBuilder(word);
            reversedWord.reverse(); 
            reversed.append(reversedWord).append(" "); 
        }


        return reversed.toString().trim();
    }
}