class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        Set<Integer> s = new HashSet<>();
        for(int i=0;i<bulbs.size();i++){
        int x=bulbs.get(i);
        if(s.contains(x)){
            s.remove(x);
        }else{
        s.add(x);
        }
        }
        List<Integer> ls = new ArrayList<>(s);
        Collections.sort(ls);
        return ls;
    }
}