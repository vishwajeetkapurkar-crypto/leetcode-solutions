class Solution {
    public int firstMatchingIndex(String s) {
        int result= -1;
        int n=s.length();

        for(int i=0 ; i<=n/2 ; i++){
            if(s.charAt(i)==s.charAt(n-i-1)){
                result=i;
                break;
            }
        }

        return result;
    }
}