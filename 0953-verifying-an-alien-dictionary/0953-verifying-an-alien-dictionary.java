class Solution {
    public boolean isAlienSorted(String[] words, String order) {
        int n=words.length;

        for(int i=0;i<n-1;i++){
            int len=Math.min(words[i].length(),words[i+1].length());
            for(int j=0;j<len;j++){
                char ch1=words[i].charAt(j);
                char ch2=words[i+1].charAt(j);

                if(order.indexOf(ch1)<order.indexOf(ch2))
                break;
                else if(ch1==ch2)
                continue;
                else
                return false;
            }
            if(words[i].length() > words[i+1].length()
                    && words[i].startsWith(words[i+1])) {
                return false;
            }
        }
        return true;
    }
}