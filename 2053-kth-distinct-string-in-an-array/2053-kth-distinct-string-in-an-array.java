class Solution {
    public String kthDistinct(String[] arr, int k) {
        
        LinkedHashMap<String,Integer> map=new LinkedHashMap<>();

        for(int i=0 ; i<arr.length; i++){
            map.put(arr[i],map.getOrDefault(arr[i],0)+1);
        }

        int count=1;

       for (Map.Entry<String, Integer> entry : map.entrySet()) {
    if (entry.getValue() < 2) {
        if (count == k) {
            return entry.getKey();
        }
        count++;
    }
}

        return "";
    }
}