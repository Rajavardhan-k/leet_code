class Solution {
    public int ladderLength(String beginWord, String endWord, List<String> wordList) {
        HashSet<String> wordSet = new HashSet<>(wordList);
        if (!wordSet.contains(endWord)) {
            return 0;
        }
        int c=1;
        Queue<String> q=new LinkedList<>();
        q.add(beginWord);
        while(!q.isEmpty()){
            int level=q.size();
            for(int i=0;i<level;i++){
                String w=q.poll();
                char ch[]=w.toCharArray();
                for(int j=0;j<ch.length;j++){
                    char a=ch[j];
                    for(char z='a';z<='z';z++){
                        if(a==z) continue;
                        ch[j]=z;
                        String n = new String(ch);
                        if (n.equals(endWord)) {
                            return c+1;
                        }
                        if (wordSet.contains(n)) {
                            q.add(n);
                            wordSet.remove(n);
                        }
                    }
                    ch[j]=a;
                }
            }
            c++;
        }
        return 0;
    }
}