class Solution {
    public String kthDistinct(String[] arr, int k) {
        LinkedHashMap<String , Integer> map = new LinkedHashMap<>();
        for(String s : arr)
        {
            map.put(s , map.getOrDefault(s,0)+1);
        }
        int flag = 0;
        for(String key : map.keySet())
        {
            if(map.get(key) == 1)
            {
                flag++;
            }
            if(flag == k)
            {
                return key;
            }
        }
        return "";
    }
}