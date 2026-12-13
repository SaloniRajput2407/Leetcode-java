class Solution {
    public String replaceDigits(String s) {
        String ans ="";
        for(int i=1;i<s.length();i+=2){
            char ch1 =s.charAt(i-1);
            char ch = s.charAt(i);
            int num=ch-'0';
            ans+=ch1;
            ans+=(char)(ch1+num);
        }
        if(ans.length()<s.length()) ans+=s.charAt(s.length()-1);
        return ans;
    }
}