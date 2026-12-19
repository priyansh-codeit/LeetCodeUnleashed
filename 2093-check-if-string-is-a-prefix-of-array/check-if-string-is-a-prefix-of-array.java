class Solution {
    public boolean isPrefixString(String s, String[] words) {
        String f= "";

        for (String word:words) {
            f= f+word;

            if (f.equals(s)) {
                return true;
            }

           
        }

        return false;
    }
}