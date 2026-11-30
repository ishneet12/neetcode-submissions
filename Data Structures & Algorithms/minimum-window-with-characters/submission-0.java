class Solution {
    public String minWindow(String s, String t) {
        HashMap<Character,Integer> mp = new HashMap<>();

        int k = t.length();
        for(int i=0;i<k;i++){
          char c = t.charAt(i);
          mp.put(c,mp.getOrDefault(c,0)+1);
        }
        int minlen = Integer.MAX_VALUE;
        int idx = -1;
        int cnt = 0;
        int l = 0;
        int r = 0;
        while(r<s.length()){
          char c = s.charAt(r);

          if(mp.containsKey(c)){
            if(mp.get(c)>0){
              cnt++;
            }
          }
          mp.put(c,mp.getOrDefault(c,0)-1);

          while(cnt==k){
            
            if(r-l+1<minlen){
              minlen = r-l+1;
              idx = l;
            }
            char d = s.charAt(l);
            if(mp.containsKey(d) ){
              if(mp.get(d)==0){
                cnt--;
              }
              mp.put(d,mp.get(d)+1);
            }
            l++;
          }
          r++;
        }
        return idx==-1 ? "" : s.substring(idx,idx+minlen);
    }
}
