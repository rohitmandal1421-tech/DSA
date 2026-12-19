class Solution {
    public int ladderLength(String beginWord, String endWord, List<String> wordList) {
        Set<String> set = new HashSet<>(wordList);
        if(!set.contains(endWord)) return 0;

        Queue<String> q = new LinkedList<>();
        q.offer(beginWord);
        int level = 1;

        while(!q.isEmpty()){
            int size = q.size();
            for(int j=0; j<size; j++){
                String word = q.poll();

                if(word.equals(endWord)) return level;

                char[] chars = word.toCharArray();
                for(int i=0; i<chars.length; i++){
                    char original = chars[i];
                    for(char ch='a';ch<='z';ch++){
                        chars[i] = ch;
                        String next = new String(chars);

                        if(set.contains(next)){
                            q.offer(next);
                            set.remove(next);
                        }
                    }
                    chars[i] = original;
                }
            }
            level++;
        }
        return 0;
    }
}