class Solution {
    public String orderlyQueue(String s, int k) {
        if(k>1){
            char arr[]=s.toCharArray();
            Arrays.sort(arr);
            return new String(arr);
        }
        String rotate = s;
        for (int i=0;i<s.length();i++) {
            s=s.substring(1)+s.charAt(0);
            if (s.compareTo(rotate)<0) {
                rotate=s;
            }
        }
        return rotate;
    }
}