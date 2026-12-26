class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
      Set<Integer> ans = new TreeSet<>();

        for(int n:bulbs){
            if(ans.contains(n)){
                ans.remove(n);
            }else{
                ans.add(n);
            }
        }

        return new ArrayList<> (ans);
    }
}