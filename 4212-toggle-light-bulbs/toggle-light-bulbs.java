class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        int arr[] = new int[101];
        for(int i = 0 ; i < bulbs.size() ; i++){
            int idx = bulbs.get(i);
            arr[idx] = 1 - arr[idx];
        }
        List<Integer> on = new ArrayList<>();
        for(int i = 0 ; i < 101 ; i++){
            if(arr[i] == 1){
                on.add(i);
            }
        }

        return on;
    }
}