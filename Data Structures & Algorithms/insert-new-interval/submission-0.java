class Solution {
    class pair {
        int f, s;

        pair(int x, int y) {
            f = x;
            s = y;
        }
    }
    public int[][] insert(int[][] in ,  int[] newIn) {
        int n = in.length;
        
        List<pair> ls = new ArrayList<>();
        int i = 0;

        while(i<n && in[i][1] < newIn[0]){
            ls.add(new pair(in[i][0] , in[i][1]));
            i++;
        }

        int a[] = new int[2];
        a[0] = newIn[0];
        a[1] = newIn[1];

        while(i<n && in[i][0] <= a[1]){
            a[0] = Math.min(a[0],in[i][0]);
            a[1] = Math.max(a[1],in[i][1]);
            i++;
        }
        ls.add(new pair(a[0] , a[1]));

        while(i<n){
            ls.add(new pair(in[i][0] , in[i][1]));
            i++;
        }
        int ans[][] = new int[ls.size()][2];

        for( i=0;i<ls.size();i++){
            ans[i][0] = ls.get(i).f;
            ans[i][1] = ls.get(i).s;
        }

        return ans;
    }
}
