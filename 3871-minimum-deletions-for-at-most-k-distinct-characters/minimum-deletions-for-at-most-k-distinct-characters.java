class Solution {
    public int minDeletion(String s, int k) {
        // HashMap<Character,Integer> mp = HashMap<>();
        int ans =0;
            int total = 0;
        int arr[] = new int[26];
        int n = s.length();
        for(int i=0;i<n;i++){
            if(arr[s.charAt(i)-'a']==0){
                total++;
            }
            arr[s.charAt(i)-'a']++;
        }
        if (total <= k) {
            return 0;
        }

        Arrays.sort(arr);
        for(int i = 0;i<26;i++){
            if(total!=k){
                if(arr[i]>0){
                    ans += arr[i];
                    total--;
                }
                else{
                    continue;
                }
            }
            else{
                break;
            } 
        }
        return ans;
    }
}