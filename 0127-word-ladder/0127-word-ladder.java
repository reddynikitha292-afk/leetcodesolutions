class Solution {
    public int ladderLength(String beginWord, String endWord, List<String> wordList) {
        HashSet<String> set=new HashSet<>(wordList);
        if(!set.contains(endWord))
         return 0;
        Queue<String> que=new LinkedList<>();
        que.add(beginWord);
        set.remove(beginWord);
        int count=1;
        while(!que.isEmpty()){
            int size=que.size();
            for(int i=0;i<size;i++){
                String word=que.poll();
                if(word.equals(endWord))
                  return count;
                char[] arr=word.toCharArray();
                for(int j=0;j<arr.length;j++){
                    char original=arr[j];
                    for(char ch='a';ch<='z';ch++){
                        arr[j]=ch;
                        String newword=new String(arr);
                        if(set.contains(newword)){
                            que.add(newword);
                            set.remove(newword);
                        }
                        
                    }
                    arr[j]=original;
                }
            }
            count++;
        }
        return 0;
    }
}