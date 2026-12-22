import java.util.HashMap;
import java.util.List;
import java.util.Arrays;


class Solution {
    public int minDeletion(String s, int k) {
        //sort the list or use a has map to keep the element and the count

        //using a hash map to keep the element and the count

        HashMap<Character, Integer> counts = new HashMap<>();

        //puts all the elements into the hash map
        for (Character c : s.toCharArray()) {
            counts.put(c, counts.getOrDefault(c, 0) + 1);
        }

        //useing for testing
        System.out.println(counts);

        //now we have all the counts we can figure out which characters have the least so we can delete them

        //we could like brute force all to find the lowest could each time and remove that and add to the to remove section

        int distinct = counts.size();
        int deletions = 0;
        

        //quick exit if they match
        if (distinct <= k) {
            return deletions;
        }

        //sort the frequencys
        Integer[] frequencies = counts.values().toArray(new Integer[0]);

        Arrays.sort(frequencies);

        //now we need to remove the counts until distinct = k
        int removeCount = distinct - k;
        for (int i = 0; i < removeCount; i++) {
            deletions += frequencies[i];
        }
        

        return deletions;
    }
}