class Solution {
    public String replaceDigits(String s) {
        StringBuilder current = new StringBuilder(s.length());
        current.append(s.charAt(0));

        for (int i = 1; i < s.length(); i ++) {
            if(i%2==0){
                current.append(s.charAt(i));
            }
            else{
                char prev = s.charAt(i - 1);
            int shift = s.charAt(i) - '0';
            current.append((char) (prev + shift));
            }
        }

        return current.toString();
    }
}