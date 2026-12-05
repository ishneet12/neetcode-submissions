class Solution {
    public int numRescueBoats(int[] arr, int k) {
        int n = arr.length;
        int l = 0;
        int r = n-1;

        Arrays.sort(arr);
        int ans = 0;
        while(l<=r){
            int left = k - arr[r];
            r--;
            ans++;
            if(arr[l]<=left){
                l++;
            }
        }
        return ans;
    }
}