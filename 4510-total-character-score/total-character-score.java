class Solution {
    public int calculateScore(String word, String chars, int[] limits) {
        int[] a = new int[26];
        for(int i = 0; i < word.length(); i++)
            a[word.charAt(i) - 'a']++;
        int ans = 0;
        for(int i = 0; i < chars.length(); i++)
            ans += Math.min(a[chars.charAt(i) - 'a'],
             limits[i]);
        return ans;
    }
}