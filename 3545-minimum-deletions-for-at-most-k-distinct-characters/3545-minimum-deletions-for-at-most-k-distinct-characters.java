class Solution {
    public int minDeletion(String s, int k) {
        HashMap<Character, Integer> map = new HashMap<>();

        for (int i = 0; i < s.length(); i++) {
            map.put(s.charAt(i), map.getOrDefault(s.charAt(i), 0) + 1);
        }

        List<Integer> freq = new ArrayList<>(map.values());
        Collections.sort(freq);

        int result = 0;

        for (int i = 0; i < freq.size()-k; i++) {
            result += freq.get(i);
        }

        return result;
    }
}