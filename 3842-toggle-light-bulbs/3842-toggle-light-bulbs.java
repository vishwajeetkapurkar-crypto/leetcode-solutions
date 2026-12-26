class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        TreeSet<Integer> activeBulbs = new TreeSet<>();

        for (int bulb : bulbs) {
            
            if (!activeBulbs.add(bulb)) {
                activeBulbs.remove(bulb);
            }
        }

        return new ArrayList<>(activeBulbs);
    }
}
