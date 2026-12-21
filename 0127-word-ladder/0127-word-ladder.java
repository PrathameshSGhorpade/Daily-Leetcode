class Solution {
    public int ladderLength(String beginWord, String endWord, List<String> wordList) {
        Set<String> dic = new HashSet<>(wordList);
        if(!dic.contains(endWord)) {
            return 0;
        }
        Queue<String> words = new LinkedList<>();
        Queue<Integer> levels = new LinkedList<>();
        words.offer(beginWord);
        levels.offer(1);
        dic.remove(beginWord);
        while(!words.isEmpty()) {
            String word = words.poll();
            int steps = levels.poll();
            if(word.equals(endWord)) {
                return steps;
            }
            char[] chars = word.toCharArray();
            for(int pos = 0; pos < chars.length; pos++) {
                char original = chars[pos];
                for(char ch = 'a'; ch <= 'z'; ch++) {
                    chars[pos] = ch;
                    String newWord = new String(chars);
                    if(dic.contains(newWord)) {
                        dic.remove(newWord);
                        words.offer(newWord);
                        levels.offer(steps + 1);
                    }
                }
                chars[pos] = original;
            }
        }
        return 0;
    }
}