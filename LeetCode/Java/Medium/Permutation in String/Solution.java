class Solution {
    public boolean checkInclusion(String p, String s) {
        if (p.length()==0||p.length()>s.length()) return false;;
        int freq1[]=new int[26];
        int freq2[]=new int[26];
        for(int i=0;i<p.length();i++){
            freq1[p.charAt(i)-'a']++;
            freq2[s.charAt(i)-'a']++;
        }
        for(int i=p.length();i<s.length();i++){
            if (Arrays.equals(freq1,freq2)) return true;
            freq2[s.charAt(i)-'a']++;
            freq2[s.charAt(i-p.length())-'a']--;
            
        }
        return(Arrays.equals(freq1,freq2));
    }
}