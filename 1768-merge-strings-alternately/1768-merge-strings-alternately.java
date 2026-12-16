class Solution {
    public String mergeAlternately(String word1, String word2) {
        StringBuilder sb=new StringBuilder();
        for(int i=0;i<Math.min(word1.length(),word2.length());i++){
            sb.append(word1.charAt(i));
            sb.append(word2.charAt(i));
        }
        int j=Math.min(word1.length(),word2.length());
            String temp="a";
            if(word1.length()<word2.length()){
                temp=word2;
            }else{
                temp=word1;
            }
        while(j<temp.length()){
            sb.append(temp.charAt(j));
            j++;
        }
        return sb.toString();
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna