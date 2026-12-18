class Solution {
    public List<String> buildArray(int[] target, int n) {
        Set<Integer> set =new HashSet<>();
        int tmax=0;
        for(int t:target){
            set.add(t);
            tmax=Math.max(t,tmax);
        }
        List<String> list=new ArrayList<>();
        for(int i=1;i<=n;i++){
            if(set.contains(i)){
                list.add("Push");
            }else{
                list.add("Push");
                list.add("Pop");
            }
            if(i==tmax)break;
        }
        return list;
    }
}