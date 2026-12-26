class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        HashSet<Integer> activeBulbs = new HashSet<>();

        for (int bulb : bulbs) {
            if (!activeBulbs.add(bulb)) {
                activeBulbs.remove(bulb);
            }
        }

        List<Integer> result = new ArrayList<>(activeBulbs);
        Collections.sort(result);
        return result;
    }
}
