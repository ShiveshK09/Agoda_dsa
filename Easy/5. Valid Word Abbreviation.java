//https://leetcode.com/problems/valid-word-abbreviation/
//Two Pointers Pattern
class Solution {
    public boolean validWordAbbreviation(String word, String abbr) {
        int i=0,j=0;
        while(j<abbr.length()){
            if(j<abbr.length() && Character.isDigit(abbr.charAt(j))){
                if(abbr.charAt(j)=='0') return false;
              int n=0;
              while(j<abbr.length() && Character.isDigit(abbr.charAt(j))){
                n=n*10+(abbr.charAt(j)-'0');
                j++;
              }
              i+=n;
            }
            else {
             if(i>=word.length() || word.charAt(i)!=abbr.charAt(j)) return false;
             i++;
             j++;
            }
        }
        return i==word.length();
    }
}
