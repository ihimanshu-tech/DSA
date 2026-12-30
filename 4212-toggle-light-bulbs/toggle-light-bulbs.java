class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        int[] arr = new int[101];
        for (int i = 0; i < bulbs.size(); i++) {
            arr[bulbs.get(i)]++;
            if (arr[bulbs.get(i)] % 2 == 0)
                arr[bulbs.get(i)] = 0;
        }
        List<Integer> list = new ArrayList<>();
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] > 0)
                list.add(i);
        }
        Collections.sort(list);
        return list;
    }
}