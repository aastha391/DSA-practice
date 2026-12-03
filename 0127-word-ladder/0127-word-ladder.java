class Solution {
    class Pair{
        String s;
        int l;

        public Pair(String s,int l){
            this.s=s;
            this.l=l;
        }
    }
    public int ladderLength(String beginWord, String endWord, List<String> wordList) {
        HashSet<String> set=new HashSet<>();
        for(int i=0;i<wordList.size();i++){
            set.add(wordList.get(i));
        }
        Queue<Pair> q=new LinkedList<>();
        q.add(new Pair(beginWord,1));
        while(!q.isEmpty()){
            String word=q.peek().s;
            int level=q.peek().l;

            q.remove();

            if(word.equals(endWord)){
                return level;
            }
            for(int i=0;i<word.length();i++){
                char[] replacedArray=word.toCharArray();
                for(char ch='a';ch<='z';ch++){
                    replacedArray[i]=ch;
                    String replaced=new String(replacedArray);
                    if(set.contains(replaced)){
                        q.add(new Pair(replaced,level+1));
                        set.remove(replaced);
                    }
                }
            }
        }
        return 0;
    }
}