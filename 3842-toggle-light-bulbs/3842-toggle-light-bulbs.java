class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {

        TreeMap<Integer, Boolean> map = new TreeMap<>();

        for (int i = 0; i < bulbs.size(); i++) {

            if (map.containsKey(bulbs.get(i))) {
                map.put(bulbs.get(i), !map.get(bulbs.get(i)));
            }

            else {
                map.put(bulbs.get(i), true);
            }
        }

        bulbs.clear();

        for (Integer key : map.keySet()) {
            if (map.get(key)) {
                bulbs.add(key); 
            }
        }

        return bulbs;
    }
}