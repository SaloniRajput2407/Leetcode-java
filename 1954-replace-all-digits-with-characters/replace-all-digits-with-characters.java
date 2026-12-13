class Solution {
    public String replaceDigits(String s) {
        // String ans ="";
        // for(int i=1;i<s.length();i+=2){
        //     char ch1 =s.charAt(i-1);
        //     char ch = s.charAt(i);
        //     int num=ch-'0';
        //     ans+=ch1;
        //     ans+=(char)(ch1+num);
        // }
        // if(ans.length()<s.length()) ans+=s.charAt(s.length()-1);
        // return ans;
        StringBuilder ans = new StringBuilder();
        for(int i=0;i<s.length();i++){
            if(i%2==0) ans.append(s.charAt(i));
            else{
                char prev = s.charAt(i-1);
                int num = s.charAt(i)-'0';
                ans.append((char)(prev+num));
            }
        }
        return ans.toString();
    }
}