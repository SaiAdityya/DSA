class Solution {
    public int firstMatchingIndex(String s) {
        int min_index = Integer.MAX_VALUE;
        for(int i = 0;i < s.length();i++){
            char first = s.charAt(i);
            char last = s.charAt(s.length() - i - 1);
            if(first == last){
                min_index = Math.min(min_index,i);
            }
        }
        if(min_index == Integer.MAX_VALUE){
            return -1;
        }
        return min_index;
    }
}