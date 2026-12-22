class Solution {
    public int minDeletion(String s, int k) {
        Integer[] freq=new Integer[26];
        Arrays.fill(freq, 0);
        for(char c:s.toCharArray()){
            freq[c-'a']++;
        }
        Arrays.sort(freq, Collections.reverseOrder());
        int cnt=0;
        int total=0;
        for(int i=0;i<26;i++){
            if(freq[i]>0){
                if(cnt<k){
                    cnt++;
                    total++;
                }else{
                    total+=freq[i];
                }
            }
        }
        return total-cnt;
    }
}