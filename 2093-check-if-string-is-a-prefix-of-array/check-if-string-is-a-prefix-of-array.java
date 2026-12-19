class Solution {
    public boolean isPrefixString(String s, String[] words) {
        int i = 0;
        String str = "";

        for (int k = 0; k < words.length; k++) {
            str += words[k];

            if (str.equals(s)) {
                return true;
            }

            if (str.length() > s.length()) {
                return false;
            }
        }

        return false;
    }
}