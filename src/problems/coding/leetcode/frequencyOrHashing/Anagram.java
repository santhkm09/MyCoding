package problems.coding.leetcode.frequencyOrHashing;

import java.util.*;

//frequency-counting pattern
/// anagram and anagram check
public class Anagram {
    public boolean isAnagram(String s, String t){

        if(s==null|| t== null || s.length()!= t.length()){
            return false;
        }
            int [] frequency= new int[26];
        for (int i=0; i<s.length(); i++){
         frequency[s.charAt(i)-'a']++;
            frequency[t.charAt(i)-'a']--;
        }
       for(int count: frequency){
           if(count!=0){
               return false;
           }
       }
       return true;

    }

    //O(n)

    public static class GroupAnagrams {
            public List<List<String>> groupAnagrams(String[] strs) {
                Map<String, List<String>> groups= new HashMap<>();
                for(String word: strs){
                    char[] characters= word.toCharArray();
                    Arrays.sort(characters);
                    String key= new String(word);
                    if(!groups.containsKey(key)){
                        groups.put(key, new ArrayList<>());
                    }
                    groups.get(key).add(word);
                }
                return new ArrayList<>(groups.values());

            }

            // Sorting one word takes: O(k log k)
            //For n words: O(n × k log k)
        //Time complexity: O(n × k log k)
        //Space complexity: O(n × k)

    }
}
