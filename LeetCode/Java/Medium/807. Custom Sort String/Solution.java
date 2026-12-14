class Solution {
    public String customSortString(String order, String s) {
        int arr[]=new int[26];
        for(int i=0;i<s.length();i++){
            arr[s.charAt(i)-'a']++;
        }
        StringBuilder ans=new StringBuilder();
        for (int i=0;i<order.length();i++) {
            char ch=order.charAt(i);
            while (arr[ch-'a']>0) {
                ans.append(ch);
                arr[ch-'a']--;
            }
        }
        for (int i=0;i<26;i++) {
            while (arr[i]>0) {
                ans.append((char) (i+'a'));
                arr[i]--;
            }
        }
        return ans.toString();
    }
}