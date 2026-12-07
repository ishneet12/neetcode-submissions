class Solution {
    public boolean lemonadeChange(int[] a) {
        int cnt5 = 0;
        int cnt10 = 0;
        int n = a.length;
        int i=0;
        while(i<n){
            if(a[i]==5){
                cnt5++;
            }
            else if(a[i]==10){
                if(cnt5>0){
                    cnt10++;
                    cnt5--;
                }
                else{
                    return false;
                }
            }
            else{
                if(cnt5>2){
                    cnt5-=3;
                }
                else if(cnt10>0 && cnt5>0){
                    cnt10--;
                    cnt5--;
                }
                else{
                    return false;
                }
            }
            i++;
        }
        return true;
    }
}